package com.example.moleculensai.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Science
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Top-level destinations rendered inside the single persistent bottom navigation bar.
 */
enum class BottomNavTab(
    val route: String,
    val label: String,
    val contentDescription: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(
        route = Screen.HomeDashboard.route,
        label = "Home",
        contentDescription = "Dashboard",
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    DISCOVER(
        route = Screen.CompoundSearch.route,
        label = "Discover",
        contentDescription = "Drug Discovery",
        selectedIcon = Icons.Rounded.Science,
        unselectedIcon = Icons.Outlined.Science
    ),
    ANALYSIS(
        route = Screen.ToxicityPrediction.route,
        label = "Analysis",
        contentDescription = "Toxicity Prediction",
        selectedIcon = Icons.Rounded.Analytics,
        unselectedIcon = Icons.Outlined.Analytics
    ),
    RESEARCH(
        route = Screen.AiResearchAssistant.route,
        label = "Research",
        contentDescription = "AI Research Assistant",
        selectedIcon = Icons.Rounded.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome
    ),
    PROFILE(
        route = Screen.UserProfile.route,
        label = "Profile",
        contentDescription = "User Profile",
        selectedIcon = Icons.Rounded.Person,
        unselectedIcon = Icons.Outlined.Person
    )
}

/**
 * Routes corresponding strictly to the 5 primary tab destinations (used for fade transitions).
 */
val topLevelBottomNavRoutes: Set<String> = BottomNavTab.entries.map { it.route }.toSet()

/**
 * Maps the current navigation route to its owning bottom navigation tab.
 * Returns null for full-screen flows (Splash, Onboarding, Auth, Admin, Navigation Menu, Profile Setup)
 * where the persistent bottom navigation bar should remain hidden.
 */
fun bottomTabForRoute(route: String?): BottomNavTab? = when (route) {
    // Home tab
    Screen.HomeDashboard.route -> BottomNavTab.HOME

    // Discover tab & drug discovery sub-screens
    Screen.CompoundSearch.route,
    Screen.CompoundDetails.route,
    Screen.TargetSelection.route,
    Screen.InputCompound.route,
    Screen.Molecular3DView.route,
    Screen.MolecularSimilarity.route,
    Screen.CompoundComparison.route,
    Screen.RecommendedCompounds.route -> BottomNavTab.DISCOVER

    // Analysis tab & prediction sub-screens
    Screen.ToxicityPrediction.route,
    Screen.MolecularFingerprint.route,
    Screen.ActivityPrediction.route,
    Screen.CombinedResults.route,
    Screen.ShapExplanation.route -> BottomNavTab.ANALYSIS

    // Research tab & AI assistant chat thread
    Screen.AiResearchAssistant.route,
    Screen.ChatExplanation.route -> BottomNavTab.RESEARCH

    // Profile tab & account/report sub-screens
    Screen.UserProfile.route,
    Screen.ResearchReport.route,
    Screen.SettingsAndLogout.route -> BottomNavTab.PROFILE

    // Hidden on Splash, Onboarding, Auth, ProfileSetup, NavigationMenu, and Admin screens
    else -> null
}
