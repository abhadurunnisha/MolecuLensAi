package com.example.moleculensai.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.moleculensai.data.remote.ApiClient
import com.example.moleculensai.data.repository.MolecuLensRepository
import com.example.moleculensai.data.repository.SampleCatalog
import com.example.moleculensai.model.AdminStats
import com.example.moleculensai.model.AnalysisHistorySummary
import com.example.moleculensai.model.ChatMessage
import com.example.moleculensai.model.CombinedAnalysisResult
import com.example.moleculensai.model.Compound
import com.example.moleculensai.model.ModelMetrics
import com.example.moleculensai.model.TargetProtein
import com.example.moleculensai.model.UserProfile
import com.example.moleculensai.utils.PdfReportGenerator
import com.example.moleculensai.utils.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File

data class MainUiState(
    val userProfile: UserProfile = UserProfile(),
    val authError: String? = null,
    val isAuthLoading: Boolean = false,
    val rememberMe: Boolean = false,
    val rememberedEmail: String = "",
    val isBackendOnline: Boolean = false,
    val isDemoMode: Boolean = true,
    val selectedDatabase: String = "All",
    val searchResults: List<Compound> = SampleCatalog.compounds,
    val recentSearches: List<String> = emptyList(),
    val selectedCompound: Compound = SampleCatalog.compounds.first(),
    val selectedTarget: TargetProtein = SampleCatalog.targets.first(),
    val currentAnalysis: CombinedAnalysisResult = SampleCatalog.generateDemoAnalysis(
        SampleCatalog.compounds.first(),
        SampleCatalog.targets.first()
    ),
    val analysisHistory: List<AnalysisHistorySummary> = emptyList(),
    val comparisonCompounds: List<Compound> = SampleCatalog.compounds.take(2),
    val chatMessages: List<ChatMessage> = emptyList(),
    val generatedPdfFile: File? = null,
    val reportMessage: String? = null,
    val adminStats: AdminStats = SampleCatalog.getSampleAdminStats(),
    val modelMetrics: List<ModelMetrics> = SampleCatalog.getSampleModelMetrics()
)

class MolecuLensViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MolecuLensRepository(application)
    private val authPrefs = application.getSharedPreferences("moleculens_auth_prefs", Context.MODE_PRIVATE)

    private val _uiState = MutableStateFlow(
        MainUiState(
            rememberMe = authPrefs.getBoolean("remember_me", false),
            rememberedEmail = if (authPrefs.getBoolean("remember_me", false)) {
                authPrefs.getString("remembered_email", "").orEmpty()
            } else {
                ""
            }
        )
    )
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val activeUser = repository.getActiveProfile()
            if (activeUser != null) {
                _uiState.update { it.copy(userProfile = activeUser) }
            }
            val online = repository.checkBackendOnline()
            _uiState.update { it.copy(isBackendOnline = online, isDemoMode = !online) }
            val metrics = repository.fetchModelMetrics()
            _uiState.update { it.copy(modelMetrics = metrics) }
        }

        viewModelScope.launch {
            repository.recentSearches.collect { searches ->
                _uiState.update { it.copy(recentSearches = searches) }
            }
        }

        viewModelScope.launch {
            repository.analysisHistory.collect { history ->
                _uiState.update { it.copy(analysisHistory = history) }
            }
        }

        viewModelScope.launch {
            repository.chatMessages.collect { messages ->
                if (messages.isEmpty()) {
                    repository.seedWelcomeChatIfNeeded()
                } else {
                    _uiState.update { it.copy(chatMessages = messages) }
                }
            }
        }
    }

    fun clearAuthError() {
        _uiState.update { it.copy(authError = null) }
    }

    fun setRememberMe(enabled: Boolean) {
        _uiState.update {
            it.copy(
                rememberMe = enabled,
                rememberedEmail = if (enabled) it.rememberedEmail else ""
            )
        }
        authPrefs.edit().apply {
            putBoolean("remember_me", enabled)
            if (!enabled) remove("remembered_email")
            apply()
        }
    }

    fun signUp(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String,
        onSuccess: () -> Unit
    ) {
        when {
            fullName.isBlank() -> {
                _uiState.update { it.copy(authError = "Please enter your full name.") }
                return
            }
            !Validators.isValidEmail(email) -> {
                _uiState.update { it.copy(authError = "Please enter a valid email address.") }
                return
            }
            !Validators.isValidPassword(password) -> {
                _uiState.update { it.copy(authError = "Password must be at least 6 characters long.") }
                return
            }
            password != confirmPassword -> {
                _uiState.update { it.copy(authError = "Passwords do not match.") }
                return
            }
        }

        viewModelScope.launch {
            val result = repository.registerUser(fullName, email, password)
            result.onSuccess { profile ->
                _uiState.update { it.copy(userProfile = profile, authError = null) }
                onSuccess()
            }.onFailure { err ->
                _uiState.update { it.copy(authError = err.message ?: "Sign up failed.") }
            }
        }
    }

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        val trimmedEmail = email.trim()
        if (!Validators.isValidEmail(trimmedEmail)) {
            _uiState.update { it.copy(authError = "Please enter a valid email address.") }
            return
        }
        if (password.isBlank()) {
            _uiState.update { it.copy(authError = "Please enter your password.") }
            return
        }

        _uiState.update { it.copy(isAuthLoading = true, authError = null) }
        viewModelScope.launch {
            val result = repository.loginUser(trimmedEmail, password)
            result.onSuccess { profile ->
                val shouldRemember = _uiState.value.rememberMe
                authPrefs.edit().apply {
                    putBoolean("remember_me", shouldRemember)
                    if (shouldRemember) {
                        putString("remembered_email", profile.email)
                    } else {
                        remove("remembered_email")
                    }
                    apply()
                }
                _uiState.update {
                    it.copy(
                        userProfile = profile,
                        authError = null,
                        isAuthLoading = false,
                        rememberedEmail = if (shouldRemember) profile.email else ""
                    )
                }
                onSuccess()
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        isAuthLoading = false,
                        authError = err.message ?: "Invalid email or password. Please try again."
                    )
                }
            }
        }
    }

    fun quickDemoLogin(onSuccess: () -> Unit) {
        val demoProfile = UserProfile(
            fullName = "Elena Vance",
            email = "elena.vance@moleculens.ai",
            institution = "Institute of Pharmaceutical Research",
            researchField = "Computational Chemistry",
            designation = "Research Scholar",
            isLoggedIn = true
        )
        _uiState.update { it.copy(userProfile = demoProfile, authError = null) }
        onSuccess()
    }

    fun saveProfile(
        institution: String,
        researchField: String,
        designation: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            val email = _uiState.value.userProfile.email
            val res = repository.saveProfileDetails(email, institution, researchField, designation)
            res.onSuccess { updated ->
                _uiState.update {
                    it.copy(
                        userProfile = updated.copy(
                            fullName = updated.fullName.ifBlank { _uiState.value.userProfile.fullName },
                            email = updated.email.ifBlank { _uiState.value.userProfile.email }
                        )
                    )
                }
                onSuccess()
            }
        }
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.logout()
            _uiState.update { it.copy(userProfile = UserProfile(), authError = null) }
            onDone()
        }
    }

    fun searchCompounds(query: String, database: String) {
        _uiState.update { it.copy(selectedDatabase = database) }
        viewModelScope.launch {
            val results = repository.searchCompounds(query, database)
            _uiState.update { it.copy(searchResults = results) }
        }
    }

    fun selectCompound(compound: Compound) {
        _uiState.update { state ->
            val target = state.selectedTarget
            val previewAnalysis = SampleCatalog.generateDemoAnalysis(compound, target)
            state.copy(
                selectedCompound = compound,
                currentAnalysis = previewAnalysis
            )
        }
    }

    fun selectTarget(target: TargetProtein) {
        _uiState.update { it.copy(selectedTarget = target) }
    }

    fun runCompoundAnalysis(name: String, smiles: String, onComplete: () -> Unit) {
        viewModelScope.launch {
            val base = _uiState.value.selectedCompound
            val compoundToAnalyze = if (base.name == name && base.smiles == smiles) {
                base
            } else {
                base.copy(
                    id = "custom_${smiles.hashCode()}",
                    name = name,
                    smiles = smiles,
                    cid = "Custom",
                    sourceDatabase = "User Input"
                )
            }
            val result = repository.analyzeCompound(compoundToAnalyze, _uiState.value.selectedTarget)
            _uiState.update {
                it.copy(
                    selectedCompound = compoundToAnalyze,
                    currentAnalysis = result,
                    isDemoMode = result.isDemoData,
                    reportMessage = null
                )
            }
            onComplete()
        }
    }

    fun loadHistoryItem(summary: AnalysisHistorySummary) {
        val found = SampleCatalog.compounds.firstOrNull { it.cid == summary.cid || it.name.equals(summary.compoundName, true) }
            ?: _uiState.value.selectedCompound
        val target = SampleCatalog.targets.firstOrNull { it.proteinName == summary.targetProtein }
            ?: _uiState.value.selectedTarget
        _uiState.update {
            it.copy(
                selectedCompound = found,
                selectedTarget = target,
                currentAnalysis = SampleCatalog.generateDemoAnalysis(found, target)
            )
        }
    }

    fun toggleComparisonCompound(compound: Compound) {
        _uiState.update { state ->
            val current = state.comparisonCompounds.toMutableList()
            val exists = current.any { it.id == compound.id }
            if (exists) {
                if (current.size > 1) current.removeAll { it.id == compound.id }
            } else {
                current.add(compound)
            }
            state.copy(comparisonCompounds = current)
        }
    }

    fun prepareComparisonWith(other: Compound) {
        _uiState.update { state ->
            val ref = state.selectedCompound
            val list = listOf(ref, other).distinctBy { it.id }
            state.copy(comparisonCompounds = list)
        }
    }

    fun sendChatMessage(text: String) {
        viewModelScope.launch {
            repository.sendChatMessage(text, _uiState.value.currentAnalysis)
        }
    }

    fun generatePdfReport() {
        val context = getApplication<Application>()
        val result = _uiState.value.currentAnalysis
        val researcher = _uiState.value.userProfile.fullName
        val pdfResult = PdfReportGenerator.generateReportPdf(context, result, researcher)
        pdfResult.onSuccess { file ->
            _uiState.update {
                it.copy(
                    generatedPdfFile = file,
                    reportMessage = "PDF saved: ${file.name}"
                )
            }
        }.onFailure { err ->
            _uiState.update {
                it.copy(reportMessage = "Failed to generate PDF: ${err.message}")
            }
        }
    }

    fun changePassword(oldPwd: String, newPwd: String) {
        viewModelScope.launch {
            repository.changePassword(_uiState.value.userProfile.email, oldPwd, newPwd)
        }
    }

    fun updateBackendUrl(url: String) {
        ApiClient.updateBaseUrl(url)
        viewModelScope.launch {
            val online = repository.checkBackendOnline()
            val metrics = repository.fetchModelMetrics()
            _uiState.update {
                it.copy(
                    isBackendOnline = online,
                    isDemoMode = !online,
                    modelMetrics = metrics
                )
            }
        }
    }
}
