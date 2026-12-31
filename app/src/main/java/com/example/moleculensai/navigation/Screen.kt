package com.example.moleculensai.navigation

/**
 * Navigation routes for all 30 MolecuLens AI screens.
 */
sealed class Screen(val route: String) {
    // Module 1: Splash and Onboarding
    data object Splash : Screen("splash")
    data object OnboardingFlow : Screen("onboarding_flow")
    data object OnboardingDiscover : Screen("onboarding_discover")
    data object OnboardingVisualize3D : Screen("onboarding_visualize_3d")
    data object OnboardingUnderstandAi : Screen("onboarding_understand_ai")

    // Module 2: User Authentication
    data object SignUp : Screen("sign_up")
    data object Login : Screen("login")
    data object ForgotPassword : Screen("forgot_password")
    data object ProfileSetup : Screen("profile_setup")

    // Module 3: Main Application
    data object HomeDashboard : Screen("home_dashboard")
    data object NavigationMenu : Screen("navigation_menu")
    data object UserProfile : Screen("user_profile")

    // Module 4: Drug Discovery and Analysis
    data object CompoundSearch : Screen("compound_search")
    data object CompoundDetails : Screen("compound_details")
    data object TargetSelection : Screen("target_selection")
    data object InputCompound : Screen("input_compound")
    data object MolecularFingerprint : Screen("molecular_fingerprint")
    data object ActivityPrediction : Screen("activity_prediction")
    data object ToxicityPrediction : Screen("toxicity_prediction")
    data object CombinedResults : Screen("combined_results")
    data object Molecular3DView : Screen("molecular_3d_view")
    data object ShapExplanation : Screen("shap_explanation")

    // Module 5: AI Research and Comparison
    data object AiResearchAssistant : Screen("ai_research_assistant")
    data object ChatExplanation : Screen("chat_explanation")
    data object MolecularSimilarity : Screen("molecular_similarity")
    data object CompoundComparison : Screen("compound_comparison")
    data object RecommendedCompounds : Screen("recommended_compounds")

    // Module 6: Reports and Administration
    data object ResearchReport : Screen("research_report")
    data object AdminLogin : Screen("admin_login")
    data object AdminDashboard : Screen("admin_dashboard")
    data object ModelManagement : Screen("model_management")
    data object SettingsAndLogout : Screen("settings_and_logout")
}
