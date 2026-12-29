package com.example.moleculensai.model

data class UserProfile(
    val fullName: String = "",
    val email: String = "",
    val institution: String = "",
    val researchField: String = "Computational Chemistry",
    val designation: String = "Research Scholar",
    val isLoggedIn: Boolean = false
)

data class Compound(
    val id: String,
    val name: String,
    val cid: String,
    val formula: String,
    val molecularWeight: Double,
    val smiles: String,
    val sourceDatabase: String, // "PubChem" or "ChEMBL"
    val category: String,
    val description: String,
    val logP: Double = 0.0,
    val hBondDonors: Int = 0,
    val hBondAcceptors: Int = 0,
    val tpsa: Double = 0.0,
    val structureKey: String = "generic" // helps render tailored 2D/3D structure
)

data class TargetProtein(
    val id: String,
    val disease: String,
    val proteinName: String,
    val uniprotId: String,
    val geneSymbol: String,
    val organism: String,
    val pdbId: String,
    val description: String,
    val activeSiteResidues: String
)

data class FingerprintData(
    val compoundName: String,
    val algorithm: String = "Morgan (ECFP4)",
    val radius: Int = 2,
    val bitLength: Int = 2048,
    val activeBits: Int,
    val density: Float,
    val previewBits: List<Boolean>,
    val keyFeatures: List<String>,
    val isDemoData: Boolean = true
)

data class ActivityPrediction(
    val randomForestLabel: String,
    val randomForestConfidence: Float,
    val xgBoostLabel: String,
    val xgBoostConfidence: Float,
    val finalPrediction: String,
    val ensembleConfidence: Float,
    val estimatedPic50: String,
    val notes: String,
    val isDemoData: Boolean = true
)

data class ToxicityPrediction(
    val classification: String, // e.g., "Low Risk", "Moderate Risk", "High Risk"
    val riskScore: Float, // 0f..1f
    val confidenceScore: Float,
    val hergRisk: String,
    val hepatotoxicityRisk: String,
    val mutagenicityRisk: String,
    val summary: String,
    val isDemoData: Boolean = true
)

data class ShapFeature(
    val name: String,
    val impactValue: Float, // positive pushes toward active/safe, negative opposes
    val description: String,
    val category: String // "Substructure", "Physicochemical", "Topological"
)

data class SimilarCompound(
    val compound: Compound,
    val tanimotoSimilarity: Float,
    val sharedSubstructures: Int,
    val activityLabel: String,
    val toxicityLabel: String
)

data class RecommendedCompound(
    val compound: Compound,
    val similarityScore: Float,
    val activityStatus: String,
    val toxicityStatus: String,
    val rationale: String,
    val priorityRank: Int
)

data class CombinedAnalysisResult(
    val analysisId: String,
    val compound: Compound,
    val target: TargetProtein,
    val fingerprint: FingerprintData,
    val activity: ActivityPrediction,
    val toxicity: ToxicityPrediction,
    val shapFeatures: List<ShapFeature>,
    val similarCompounds: List<SimilarCompound>,
    val recommendedCompounds: List<RecommendedCompound>,
    val overallAssessment: String,
    val recommendationTag: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isDemoData: Boolean = true
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis(),
    val tags: List<String> = emptyList()
)

data class Atom3D(
    val x: Float,
    val y: Float,
    val z: Float,
    val element: String // "C", "O", "N", "H", "S", "F", "Cl"
)

data class Bond3D(
    val from: Int,
    val to: Int,
    val order: Int = 1 // 1 = single, 2 = double
)

data class Molecule3D(
    val atoms: List<Atom3D>,
    val bonds: List<Bond3D>
)

data class AdminStats(
    val totalResearchers: Int,
    val totalCompounds: Int,
    val totalPredictions: Int,
    val systemUptime: String,
    val dailyPredictionsTrend: List<Float>,
    val activeModelsCount: Int,
    val isDemoData: Boolean = true
)

data class ModelMetrics(
    val id: String,
    val name: String,
    val version: String,
    val framework: String,
    val status: String,
    val lastUpdated: String,
    val accuracy: Float,
    val precision: Float,
    val recall: Float,
    val f1Score: Float,
    val trainingDataset: String,
    val isDemoData: Boolean = true
)

data class AnalysisHistorySummary(
    val id: String,
    val compoundName: String,
    val cid: String,
    val targetProtein: String,
    val activityLabel: String,
    val toxicityLabel: String,
    val timestamp: Long,
    val isDemoData: Boolean
)
