package com.example.moleculensai.data.repository

import android.content.Context
import com.example.moleculensai.data.local.AnalysisHistoryEntity
import com.example.moleculensai.data.local.ChatMessageEntity
import com.example.moleculensai.data.local.MolecuLensDatabase
import com.example.moleculensai.data.local.SearchHistoryEntity
import com.example.moleculensai.data.local.UserEntity
import com.example.moleculensai.data.remote.AnalyzeRequestDto
import com.example.moleculensai.data.remote.ApiClient
import com.example.moleculensai.data.remote.ChatRequestDto
import com.example.moleculensai.model.ActivityPrediction
import com.example.moleculensai.model.AnalysisHistorySummary
import com.example.moleculensai.model.ChatMessage
import com.example.moleculensai.model.CombinedAnalysisResult
import com.example.moleculensai.model.Compound
import com.example.moleculensai.model.ModelMetrics
import com.example.moleculensai.model.TargetProtein
import com.example.moleculensai.model.ToxicityPrediction
import com.example.moleculensai.model.UserProfile
import com.example.moleculensai.utils.Validators
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.util.UUID

class MolecuLensRepository(context: Context) {

    private val dao = MolecuLensDatabase.getInstance(context).dao()
    private val api get() = ApiClient.getService()

    val recentSearches: Flow<List<String>> = dao.observeRecentSearches()
        .map { list -> list.map { it.query } }

    val analysisHistory: Flow<List<AnalysisHistorySummary>> = dao.observeAnalysisHistory()
        .map { list ->
            list.map {
                AnalysisHistorySummary(
                    id = it.id,
                    compoundName = it.compoundName,
                    cid = it.cid,
                    targetProtein = it.targetProtein,
                    activityLabel = it.activityLabel,
                    toxicityLabel = it.toxicityLabel,
                    timestamp = it.timestamp,
                    isDemoData = it.isDemoData
                )
            }
        }

    val chatMessages: Flow<List<ChatMessage>> = dao.observeChatMessages()
        .map { list ->
            list.map {
                ChatMessage(
                    id = it.id,
                    text = it.text,
                    isUser = it.isUser,
                    timestamp = it.timestamp,
                    tags = if (it.tagsCsv.isBlank()) emptyList() else it.tagsCsv.split(",")
                )
            }
        }

    suspend fun getActiveProfile(): UserProfile? = withContext(Dispatchers.IO) {
        dao.getActiveUser()?.toDomain()
    }

    suspend fun registerUser(
        fullName: String,
        email: String,
        password: String
    ): Result<UserProfile> = withContext(Dispatchers.IO) {
        val normalizedEmail = email.trim().lowercase()
        val existing = dao.getUserByEmail(normalizedEmail)
        if (existing != null) {
            return@withContext Result.failure(IllegalStateException("An account with this email already exists."))
        }
        dao.clearActiveSessions()
        val entity = UserEntity(
            email = normalizedEmail,
            fullName = fullName.trim(),
            passwordHash = Validators.sha256(password),
            institution = "",
            researchField = SampleCatalog.researchFields.first(),
            designation = SampleCatalog.designations.first(),
            isActiveSession = true
        )
        dao.upsertUser(entity)
        Result.success(entity.toDomain())
    }

    suspend fun loginUser(email: String, password: String): Result<UserProfile> = withContext(Dispatchers.IO) {
        val normalizedEmail = email.trim().lowercase()
        val user = dao.getUserByEmail(normalizedEmail)
            ?: return@withContext Result.failure(IllegalArgumentException("No local account found for this email. Please sign up first."))
        if (user.passwordHash != Validators.sha256(password)) {
            return@withContext Result.failure(IllegalArgumentException("Incorrect password. Please try again."))
        }
        dao.clearActiveSessions()
        dao.markSessionActive(normalizedEmail)
        Result.success(user.copy(isActiveSession = true).toDomain())
    }

    suspend fun saveProfileDetails(
        email: String,
        institution: String,
        researchField: String,
        designation: String
    ): Result<UserProfile> = withContext(Dispatchers.IO) {
        val normalizedEmail = email.trim().lowercase()
        val current = dao.getUserByEmail(normalizedEmail) ?: dao.getActiveUser()
        val updated = if (current != null) {
            current.copy(
                institution = institution.trim(),
                researchField = researchField,
                designation = designation,
                isActiveSession = true
            )
        } else {
            UserEntity(
                email = normalizedEmail.ifBlank { "researcher@moleculens.ai" },
                fullName = "Researcher",
                passwordHash = "",
                institution = institution.trim(),
                researchField = researchField,
                designation = designation,
                isActiveSession = true
            )
        }
        dao.upsertUser(updated)
        Result.success(updated.toDomain())
    }

    suspend fun changePassword(email: String, oldPassword: String, newPassword: String): Result<Unit> =
        withContext(Dispatchers.IO) {
            val user = dao.getUserByEmail(email.trim().lowercase()) ?: dao.getActiveUser()
                ?: return@withContext Result.failure(IllegalStateException("No active account found."))
            if (user.passwordHash.isNotEmpty() && user.passwordHash != Validators.sha256(oldPassword)) {
                return@withContext Result.failure(IllegalArgumentException("Current password is incorrect."))
            }
            dao.upsertUser(user.copy(passwordHash = Validators.sha256(newPassword)))
            Result.success(Unit)
        }

    suspend fun logout() = withContext(Dispatchers.IO) {
        dao.clearActiveSessions()
    }

    suspend fun recordSearch(query: String) = withContext(Dispatchers.IO) {
        val trimmed = query.trim()
        if (trimmed.isNotEmpty()) {
            dao.insertSearch(SearchHistoryEntity(query = trimmed))
        }
    }

    suspend fun searchCompounds(query: String, database: String): List<Compound> =
        withContext(Dispatchers.IO) {
            val trimmed = query.trim()
            if (trimmed.isNotEmpty()) {
                dao.insertSearch(SearchHistoryEntity(query = trimmed))
            }
            // Attempt FastAPI backend first; seamlessly fall back to curated local reference catalog
            val remoteResults = runCatching {
                api.searchCompounds(trimmed, database).map { dto ->
                    Compound(
                        id = dto.id,
                        name = dto.name,
                        cid = dto.cid,
                        formula = dto.formula,
                        molecularWeight = dto.molecular_weight,
                        smiles = dto.smiles,
                        sourceDatabase = dto.source_database,
                        category = dto.category,
                        description = dto.description,
                        logP = dto.log_p,
                        hBondDonors = dto.hbd,
                        hBondAcceptors = dto.hba,
                        tpsa = dto.tpsa
                    )
                }
            }.getOrNull()

            if (!remoteResults.isNullOrEmpty()) return@withContext remoteResults

            SampleCatalog.compounds.filter { c ->
                val matchesDb = database == "All" || c.sourceDatabase.equals(database, ignoreCase = true)
                val matchesQuery = trimmed.isBlank() ||
                    c.name.contains(trimmed, ignoreCase = true) ||
                    c.cid.contains(trimmed, ignoreCase = true) ||
                    c.smiles.contains(trimmed, ignoreCase = true) ||
                    c.formula.contains(trimmed, ignoreCase = true) ||
                    c.category.contains(trimmed, ignoreCase = true)
                matchesDb && matchesQuery
            }
        }

    suspend fun analyzeCompound(
        compound: Compound,
        target: TargetProtein
    ): CombinedAnalysisResult = withContext(Dispatchers.IO) {
        val baseDemo = SampleCatalog.generateDemoAnalysis(compound, target)

        val remote = runCatching {
            api.analyzeCompound(
                AnalyzeRequestDto(
                    smiles = compound.smiles,
                    compound_name = compound.name,
                    target_protein = target.proteinName,
                    uniprot_id = target.uniprotId
                )
            )
        }.getOrNull()

        val result = if (remote != null) {
            baseDemo.copy(
                fingerprint = baseDemo.fingerprint.copy(
                    activeBits = remote.fingerprint_active_bits,
                    density = remote.fingerprint_active_bits / 2048f,
                    isDemoData = false
                ),
                activity = ActivityPrediction(
                    randomForestLabel = remote.rf_label,
                    randomForestConfidence = remote.rf_confidence,
                    xgBoostLabel = remote.xgb_label,
                    xgBoostConfidence = remote.xgb_confidence,
                    finalPrediction = remote.final_activity,
                    ensembleConfidence = remote.ensemble_confidence,
                    estimatedPic50 = remote.estimated_pic50,
                    notes = "Live prediction returned from FastAPI backend.",
                    isDemoData = false
                ),
                toxicity = ToxicityPrediction(
                    classification = remote.toxicity_label,
                    riskScore = remote.toxicity_risk_score,
                    confidenceScore = remote.toxicity_confidence,
                    hergRisk = if (remote.toxicity_risk_score > 0.6f) "Elevated" else "Low",
                    hepatotoxicityRisk = if (remote.toxicity_risk_score > 0.5f) "Moderate" else "Low",
                    mutagenicityRisk = if (remote.toxicity_risk_score > 0.7f) "Watch" else "Low",
                    summary = "Live toxicity screening result from FastAPI backend.",
                    isDemoData = false
                ),
                overallAssessment = remote.overall_assessment,
                recommendationTag = remote.final_activity,
                isDemoData = false
            )
        } else {
            baseDemo
        }

        dao.insertAnalysisHistory(
            AnalysisHistoryEntity(
                id = result.analysisId,
                compoundId = compound.id,
                compoundName = compound.name,
                cid = compound.cid,
                smiles = compound.smiles,
                targetProtein = target.proteinName,
                activityLabel = result.activity.finalPrediction,
                toxicityLabel = result.toxicity.classification,
                ensembleConfidence = result.activity.ensembleConfidence,
                timestamp = result.timestamp,
                isDemoData = result.isDemoData
            )
        )
        result
    }

    suspend fun sendChatMessage(
        userText: String,
        analysis: CombinedAnalysisResult?
    ) = withContext(Dispatchers.IO) {
        val userMsg = ChatMessageEntity(
            id = UUID.randomUUID().toString(),
            text = userText.trim(),
            isUser = true,
            timestamp = System.currentTimeMillis()
        )
        dao.insertChatMessage(userMsg)

        val remoteReply = runCatching {
            api.sendChatPrompt(
                ChatRequestDto(
                    message = userText.trim(),
                    compound_name = analysis?.compound?.name,
                    smiles = analysis?.compound?.smiles,
                    target_protein = analysis?.target?.proteinName
                )
            )
        }.getOrNull()

        val (replyText, tags) = if (remoteReply != null) {
            remoteReply.reply to remoteReply.tags
        } else {
            SampleCatalog.generateLocalAssistantReply(userText, analysis)
        }

        dao.insertChatMessage(
            ChatMessageEntity(
                id = UUID.randomUUID().toString(),
                text = replyText,
                isUser = false,
                tagsCsv = tags.joinToString(","),
                timestamp = System.currentTimeMillis() + 50
            )
        )
    }

    suspend fun seedWelcomeChatIfNeeded() = withContext(Dispatchers.IO) {
        // Seed only handled via ViewModel check when empty
        dao.insertChatMessage(
            ChatMessageEntity(
                id = "welcome_msg",
                text = "Hello! I'm your MolecuLens AI Research Assistant. Ask me to explain SHAP feature contributions, compare compounds, evaluate toxicity endpoints, or suggest structural analogs.",
                isUser = false,
                tagsCsv = "Welcome,Explainable AI",
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun fetchModelMetrics(): List<ModelMetrics> = withContext(Dispatchers.IO) {
        val remote = runCatching { api.getModelMetrics() }.getOrNull()
        if (!remote.isNullOrEmpty()) {
            remote.map {
                ModelMetrics(
                    id = it.id,
                    name = it.name,
                    version = it.version,
                    framework = it.framework,
                    status = it.status,
                    lastUpdated = "Live",
                    accuracy = it.accuracy,
                    precision = it.precision,
                    recall = it.recall,
                    f1Score = it.f1_score,
                    trainingDataset = "Connected FastAPI Model Registry",
                    isDemoData = false
                )
            }
        } else {
            SampleCatalog.getSampleModelMetrics()
        }
    }

    suspend fun checkBackendOnline(): Boolean = withContext(Dispatchers.IO) {
        runCatching { api.healthCheck().status.equals("ok", ignoreCase = true) }.getOrDefault(false)
    }

    private fun UserEntity.toDomain() = UserProfile(
        fullName = fullName,
        email = email,
        institution = institution,
        researchField = researchField,
        designation = designation,
        isLoggedIn = isActiveSession
    )
}
