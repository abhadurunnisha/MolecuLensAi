package com.example.moleculensai.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * Retrofit contract for the modular Python FastAPI backend (RDKit + Random Forest + XGBoost + SHAP).
 *
 * Expected FastAPI endpoints:
 *   GET  /health
 *   GET  /api/v1/compounds/search?query=&database=
 *   POST /api/v1/predict/analyze
 *   POST /api/v1/assistant/chat
 *   GET  /api/v1/admin/models
 */
interface MolecuLensApiService {

    @GET("health")
    suspend fun healthCheck(): HealthResponse

    @GET("api/v1/compounds/search")
    suspend fun searchCompounds(
        @Query("query") query: String,
        @Query("database") database: String = "All"
    ): List<CompoundDto>

    @POST("api/v1/predict/analyze")
    suspend fun analyzeCompound(
        @Body request: AnalyzeRequestDto
    ): AnalysisResponseDto

    @POST("api/v1/assistant/chat")
    suspend fun sendChatPrompt(
        @Body request: ChatRequestDto
    ): ChatResponseDto

    @GET("api/v1/admin/models")
    suspend fun getModelMetrics(): List<ModelMetricDto>
}

data class HealthResponse(
    val status: String,
    val version: String
)

data class CompoundDto(
    val id: String,
    val name: String,
    val cid: String,
    val formula: String,
    val molecular_weight: Double,
    val smiles: String,
    val source_database: String,
    val category: String,
    val description: String,
    val log_p: Double = 0.0,
    val hbd: Int = 0,
    val hba: Int = 0,
    val tpsa: Double = 0.0
)

data class AnalyzeRequestDto(
    val smiles: String,
    val compound_name: String,
    val target_protein: String,
    val uniprot_id: String,
    val radius: Int = 2,
    val n_bits: Int = 2048
)

data class AnalysisResponseDto(
    val fingerprint_active_bits: Int,
    val rf_label: String,
    val rf_confidence: Float,
    val xgb_label: String,
    val xgb_confidence: Float,
    val final_activity: String,
    val ensemble_confidence: Float,
    val estimated_pic50: String,
    val toxicity_label: String,
    val toxicity_risk_score: Float,
    val toxicity_confidence: Float,
    val overall_assessment: String
)

data class ChatRequestDto(
    val message: String,
    val compound_name: String?,
    val smiles: String?,
    val target_protein: String?
)

data class ChatResponseDto(
    val reply: String,
    val tags: List<String> = emptyList()
)

data class ModelMetricDto(
    val id: String,
    val name: String,
    val version: String,
    val framework: String,
    val status: String,
    val accuracy: Float,
    val precision: Float,
    val recall: Float,
    val f1_score: Float
)
