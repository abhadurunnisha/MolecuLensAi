package com.example.moleculensai.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.moleculensai.components.MolecuLensBottomBar
import com.example.moleculensai.data.repository.SampleCatalog
import com.example.moleculensai.ui.admin.AdminDashboardScreen
import com.example.moleculensai.ui.admin.AdminLoginScreen
import com.example.moleculensai.ui.admin.ModelManagementScreen
import com.example.moleculensai.ui.assistant.AiResearchAssistantScreen
import com.example.moleculensai.ui.assistant.ChatExplanationScreen
import com.example.moleculensai.ui.authentication.ForgotPasswordScreen
import com.example.moleculensai.ui.authentication.LoginScreen
import com.example.moleculensai.ui.authentication.ProfileSetupScreen
import com.example.moleculensai.ui.authentication.SignUpScreen
import com.example.moleculensai.ui.compound.CompoundComparisonScreen
import com.example.moleculensai.ui.compound.CompoundDetailsScreen
import com.example.moleculensai.ui.compound.CompoundSearchScreen
import com.example.moleculensai.ui.compound.InputCompoundScreen
import com.example.moleculensai.ui.compound.Molecular3DViewScreen
import com.example.moleculensai.ui.compound.MolecularSimilarityScreen
import com.example.moleculensai.ui.compound.RecommendedCompoundsScreen
import com.example.moleculensai.ui.compound.TargetSelectionScreen
import com.example.moleculensai.ui.dashboard.HomeDashboardScreen
import com.example.moleculensai.ui.dashboard.NavigationMenuScreen
import com.example.moleculensai.ui.onboarding.OnboardingDiscoverScreen
import com.example.moleculensai.ui.onboarding.OnboardingFlow
import com.example.moleculensai.ui.onboarding.OnboardingUnderstandAiScreen
import com.example.moleculensai.ui.onboarding.OnboardingVisualize3DScreen
import com.example.moleculensai.ui.prediction.ActivityPredictionScreen
import com.example.moleculensai.ui.prediction.CombinedResultsScreen
import com.example.moleculensai.ui.prediction.MolecularFingerprintScreen
import com.example.moleculensai.ui.prediction.ShapExplanationScreen
import com.example.moleculensai.ui.prediction.ToxicityPredictionScreen
import com.example.moleculensai.ui.profile.UserProfileScreen
import com.example.moleculensai.ui.reports.ResearchReportScreen
import com.example.moleculensai.ui.settings.SettingsAndLogoutScreen
import com.example.moleculensai.ui.splash.SplashScreen
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.viewmodel.MolecuLensViewModel

private fun NavHostController.navigateToBottomTab(tab: BottomNavTab) {
    val currentRoute = currentDestination?.route
    if (currentRoute == tab.route) return

    // If tapping the active tab while on one of its nested screens, pop back to its root
    // when that root is already present on the back stack.
    if (bottomTabForRoute(currentRoute) == tab && popBackStack(tab.route, inclusive = false)) {
        return
    }

    navigate(tab.route) {
        popUpTo(Screen.HomeDashboard.route) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun AppNavigation(
    viewModel: MolecuLensViewModel,
    navController: NavHostController = rememberNavController()
) {
    val state by viewModel.uiState.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val activeBottomTab = bottomTabForRoute(navBackStackEntry?.destination?.route)

    Scaffold(
        containerColor = BackgroundWhite,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (activeBottomTab != null) {
                MolecuLensBottomBar(
                    currentTab = activeBottomTab,
                    onSelectTab = { tab -> navController.navigateToBottomTab(tab) }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            enterTransition = {
                val isTabSwitch = initialState.destination.route in topLevelBottomNavRoutes &&
                    targetState.destination.route in topLevelBottomNavRoutes
                if (isTabSwitch) {
                    fadeIn(animationSpec = tween(200))
                } else {
                    fadeIn(animationSpec = tween(220)) + slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(240)
                    )
                }
            },
            exitTransition = {
                fadeOut(animationSpec = tween(160))
            },
            popEnterTransition = {
                val isTabSwitch = initialState.destination.route in topLevelBottomNavRoutes &&
                    targetState.destination.route in topLevelBottomNavRoutes
                if (isTabSwitch) {
                    fadeIn(animationSpec = tween(200))
                } else {
                    fadeIn(animationSpec = tween(220)) + slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Right,
                        animationSpec = tween(240)
                    )
                }
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(160))
            }
        ) {
        // ==================== MODULE 1: SPLASH & ONBOARDING ====================
        // Screen 01
        composable(Screen.Splash.route) {
            SplashScreen(
                onFinished = {
                    val dest = if (state.userProfile.isLoggedIn) {
                        Screen.HomeDashboard.route
                    } else {
                        Screen.OnboardingFlow.route
                    }
                    navController.navigate(dest) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // Connected 3-page Onboarding Flow (Screens 01 → 02 → 03 → Login)
        composable(Screen.OnboardingFlow.route) {
            OnboardingFlow(
                onFinishedToLogin = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.Login.route)
                }
            )
        }

        // Screen 02
        composable(Screen.OnboardingDiscover.route) {
            OnboardingDiscoverScreen(
                onNext = { navController.navigate(Screen.OnboardingVisualize3D.route) },
                onLogin = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.Login.route)
                },
                onSignUp = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.SignUp.route)
                }
            )
        }

        // Screen 03
        composable(Screen.OnboardingVisualize3D.route) {
            OnboardingVisualize3DScreen(
                onNext = { navController.navigate(Screen.OnboardingUnderstandAi.route) },
                onBack = { navController.popBackStack() },
                onSkip = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.Login.route)
                }
            )
        }

        // Screen 04
        composable(Screen.OnboardingUnderstandAi.route) {
            OnboardingUnderstandAiScreen(
                onGetStarted = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.Login.route)
                },
                onLogin = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.Login.route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        // ==================== MODULE 2: AUTHENTICATION ====================
        // Screen 05
        composable(Screen.SignUp.route) {
            SignUpScreen(
                errorMessage = state.authError,
                onCreateAccount = { name, email, pwd, confirm ->
                    viewModel.signUp(name, email, pwd, confirm) {
                        navController.navigate(Screen.ProfileSetup.route)
                    }
                },
                onNavigateToLogin = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.Login.route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 06
        composable(Screen.Login.route) {
            LoginScreen(
                errorMessage = state.authError,
                isLoading = state.isAuthLoading,
                rememberMe = state.rememberMe,
                rememberedEmail = state.rememberedEmail,
                onRememberMeChange = { viewModel.setRememberMe(it) },
                onClearError = { viewModel.clearAuthError() },
                onLogin = { email, pwd ->
                    viewModel.login(email, pwd) {
                        navController.navigate(Screen.HomeDashboard.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                },
                onForgotPassword = { navController.navigate(Screen.ForgotPassword.route) },
                onNavigateToSignUp = {
                    viewModel.clearAuthError()
                    navController.navigate(Screen.SignUp.route)
                },
                onNavigateToAdminLogin = { navController.navigate(Screen.AdminLogin.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 07
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onBackToLogin = { navController.popBackStack() }
            )
        }

        // Screen 08
        composable(Screen.ProfileSetup.route) {
            ProfileSetupScreen(
                currentProfile = state.userProfile,
                onSaveProfile = { inst, field, desig ->
                    viewModel.saveProfile(inst, field, desig) {
                        val openedFromProfile =
                            navController.previousBackStackEntry?.destination?.route == Screen.UserProfile.route
                        if (openedFromProfile) {
                            navController.popBackStack()
                        } else {
                            navController.navigate(Screen.HomeDashboard.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        // ==================== MODULE 3: MAIN DASHBOARD ====================
        // Screen 09
        composable(Screen.HomeDashboard.route) {
            HomeDashboardScreen(
                userProfile = state.userProfile,
                history = state.analysisHistory,
                isDemoMode = state.isDemoMode,
                onOpenMenu = { navController.navigate(Screen.NavigationMenu.route) },
                onAnalyseCompound = { navController.navigateToBottomTab(BottomNavTab.DISCOVER) },
                onSearchCompounds = { navController.navigateToBottomTab(BottomNavTab.DISCOVER) },
                onMyAnalysis = { navController.navigate(Screen.CombinedResults.route) },
                onChatAssistant = { navController.navigateToBottomTab(BottomNavTab.RESEARCH) },
                onReports = { navController.navigate(Screen.ResearchReport.route) },
                on3DView = { navController.navigate(Screen.Molecular3DView.route) },
                onCompare = { navController.navigate(Screen.CompoundComparison.route) },
                onRecommended = { navController.navigate(Screen.RecommendedCompounds.route) },
                onHistoryItemClick = { summary ->
                    viewModel.loadHistoryItem(summary)
                    navController.navigate(Screen.CombinedResults.route)
                }
            )
        }

        // Screen 10
        composable(Screen.NavigationMenu.route) {
            NavigationMenuScreen(
                userProfile = state.userProfile,
                onClose = { navController.popBackStack() },
                onReports = { navController.navigate(Screen.ResearchReport.route) },
                onSettings = { navController.navigate(Screen.SettingsAndLogout.route) },
                onAdminPortal = { navController.navigate(Screen.AdminLogin.route) },
                onLogout = {
                    viewModel.logout {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                }
            )
        }

        // User Profile (Profile bottom navigation tab)
        composable(Screen.UserProfile.route) {
            UserProfileScreen(
                userProfile = state.userProfile,
                savedAnalysesCount = state.analysisHistory.size,
                isDemoMode = state.isDemoMode,
                onEditProfile = { navController.navigate(Screen.ProfileSetup.route) },
                onOpenReports = { navController.navigate(Screen.ResearchReport.route) },
                onOpenSettings = { navController.navigate(Screen.SettingsAndLogout.route) },
                onOpenAdminPortal = { navController.navigate(Screen.AdminLogin.route) },
                onLogout = {
                    viewModel.logout {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                }
            )
        }

        // ==================== MODULE 4: DRUG DISCOVERY & ANALYSIS ====================
        // Screen 11
        composable(Screen.CompoundSearch.route) {
            CompoundSearchScreen(
                searchResults = state.searchResults,
                recentSearches = state.recentSearches,
                selectedDatabase = state.selectedDatabase,
                onSearch = { q, db -> viewModel.searchCompounds(q, db) },
                onCompoundClick = { cmp ->
                    viewModel.selectCompound(cmp)
                    navController.navigate(Screen.CompoundDetails.route)
                },
                onInputCustomSmiles = { navController.navigate(Screen.InputCompound.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 12
        composable(Screen.CompoundDetails.route) {
            CompoundDetailsScreen(
                compound = state.selectedCompound,
                onAnalyseCompound = { navController.navigate(Screen.TargetSelection.route) },
                onOpen3DView = { navController.navigate(Screen.Molecular3DView.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 13
        composable(Screen.TargetSelection.route) {
            TargetSelectionScreen(
                selectedCompound = state.selectedCompound,
                selectedTarget = state.selectedTarget,
                onTargetConfirmed = { target ->
                    viewModel.selectTarget(target)
                    navController.navigate(Screen.InputCompound.route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 14
        composable(Screen.InputCompound.route) {
            InputCompoundScreen(
                compound = state.selectedCompound,
                target = state.selectedTarget,
                onAnalyse = { name, smiles ->
                    viewModel.runCompoundAnalysis(name, smiles) {
                        navController.navigate(Screen.MolecularFingerprint.route)
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 15
        composable(Screen.MolecularFingerprint.route) {
            MolecularFingerprintScreen(
                fingerprint = state.currentAnalysis.fingerprint,
                onContinueToActivity = { navController.navigate(Screen.ActivityPrediction.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 16
        composable(Screen.ActivityPrediction.route) {
            ActivityPredictionScreen(
                compoundName = state.currentAnalysis.compound.name,
                targetName = state.currentAnalysis.target.proteinName,
                activity = state.currentAnalysis.activity,
                onViewToxicity = { navController.navigate(Screen.ToxicityPrediction.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 17
        composable(Screen.ToxicityPrediction.route) {
            ToxicityPredictionScreen(
                compoundName = state.currentAnalysis.compound.name,
                toxicity = state.currentAnalysis.toxicity,
                onViewCombinedResults = { navController.navigate(Screen.CombinedResults.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 18
        composable(Screen.CombinedResults.route) {
            CombinedResultsScreen(
                result = state.currentAnalysis,
                onViewShapExplanation = { navController.navigate(Screen.ShapExplanation.route) },
                onView3D = { navController.navigate(Screen.Molecular3DView.route) },
                onOpenReport = { navController.navigate(Screen.ResearchReport.route) },
                onOpenSimilarity = { navController.navigate(Screen.MolecularSimilarity.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 19
        composable(Screen.Molecular3DView.route) {
            Molecular3DViewScreen(
                compound = state.selectedCompound,
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 20
        composable(Screen.ShapExplanation.route) {
            ShapExplanationScreen(
                compoundName = state.currentAnalysis.compound.name,
                features = state.currentAnalysis.shapFeatures,
                isDemoData = state.currentAnalysis.isDemoData,
                onAskAiAssistant = { navController.navigate(Screen.AiResearchAssistant.route) },
                onGenerateReport = { navController.navigate(Screen.ResearchReport.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // ==================== MODULE 5: AI RESEARCH & COMPARISON ====================
        // Screen 21
        composable(Screen.AiResearchAssistant.route) {
            AiResearchAssistantScreen(
                activeCompoundName = state.currentAnalysis.compound.name,
                isDemoMode = state.isDemoMode,
                onAskQuestion = { question ->
                    viewModel.sendChatMessage(question)
                    navController.navigate(Screen.ChatExplanation.route)
                },
                onOpenChatThread = { navController.navigate(Screen.ChatExplanation.route) },
                onOpenSimilarCompounds = { navController.navigate(Screen.MolecularSimilarity.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 22
        composable(Screen.ChatExplanation.route) {
            ChatExplanationScreen(
                messages = state.chatMessages,
                compoundName = state.currentAnalysis.compound.name,
                onSendMessage = { viewModel.sendChatMessage(it) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 23
        composable(Screen.MolecularSimilarity.route) {
            MolecularSimilarityScreen(
                referenceCompound = state.currentAnalysis.compound,
                similarCompounds = state.currentAnalysis.similarCompounds,
                isDemoData = state.currentAnalysis.isDemoData,
                onCompareCompound = { other ->
                    viewModel.prepareComparisonWith(other)
                    navController.navigate(Screen.CompoundComparison.route)
                },
                onViewMoreRecommendations = { navController.navigate(Screen.RecommendedCompounds.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 24
        composable(Screen.CompoundComparison.route) {
            CompoundComparisonScreen(
                allCompounds = SampleCatalog.compounds,
                selectedCompounds = state.comparisonCompounds,
                onToggleCompound = { viewModel.toggleComparisonCompound(it) },
                onOpenRecommendations = { navController.navigate(Screen.RecommendedCompounds.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 25
        composable(Screen.RecommendedCompounds.route) {
            RecommendedCompoundsScreen(
                recommendations = state.currentAnalysis.recommendedCompounds,
                isDemoData = state.currentAnalysis.isDemoData,
                onSelectCompound = { cmp ->
                    viewModel.selectCompound(cmp)
                    navController.navigate(Screen.CompoundDetails.route)
                },
                onViewAllCatalog = { navController.navigate(Screen.CompoundSearch.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // ==================== MODULE 6: REPORTS & ADMINISTRATION ====================
        // Screen 26
        composable(Screen.ResearchReport.route) {
            ResearchReportScreen(
                result = state.currentAnalysis,
                generatedPdfFile = state.generatedPdfFile,
                reportMessage = state.reportMessage,
                onGeneratePdf = { viewModel.generatePdfReport() },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 27
        composable(Screen.AdminLogin.route) {
            AdminLoginScreen(
                onAdminAuthenticated = { navController.navigate(Screen.AdminDashboard.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 28
        composable(Screen.AdminDashboard.route) {
            AdminDashboardScreen(
                stats = state.adminStats,
                onManageModels = { navController.navigate(Screen.ModelManagement.route) },
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 29
        composable(Screen.ModelManagement.route) {
            ModelManagementScreen(
                models = state.modelMetrics,
                onBack = { navController.popBackStack() }
            )
        }

        // Screen 30
        composable(Screen.SettingsAndLogout.route) {
            SettingsAndLogoutScreen(
                userProfile = state.userProfile,
                onChangePassword = { oldPwd, newPwd -> viewModel.changePassword(oldPwd, newPwd) },
                onUpdateBackendUrl = { viewModel.updateBackendUrl(it) },
                onLogout = {
                    viewModel.logout {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
    }
}
