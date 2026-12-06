package com.example.mystudyapp.ui.navigation

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mystudyapp.data.local.ProgressLocalStore
import com.example.mystudyapp.data.model.AuthState
import com.example.mystudyapp.data.model.StreakUpdateResult
import com.example.mystudyapp.data.repository.ProgressRepositoryImpl
import com.example.mystudyapp.ui.component.AppUsageTimeTracker
import com.example.mystudyapp.ui.component.chatbot.ParrotChatModal
import com.example.mystudyapp.ui.component.chatbot.ParrotFloatingMascot
import com.example.mystudyapp.ui.component.shared.StreakCelebrationDialog
import com.example.mystudyapp.ui.screen.auth.LoginScreen
import com.example.mystudyapp.ui.screen.auth.RegisterScreen
import com.example.mystudyapp.ui.screen.auth.VerifyEmailScreen
import com.example.mystudyapp.ui.screen.dictionary.DictionaryScreen
import com.example.mystudyapp.ui.screen.game.GameScreen
import com.example.mystudyapp.ui.screen.grammar.GrammarScreen
import com.example.mystudyapp.ui.screen.profile.ProfileScreen
import com.example.mystudyapp.ui.screen.home.HomeScreen
import com.example.mystudyapp.ui.screen.learn.LearnScreen
import com.example.mystudyapp.ui.screen.learn.LevelUnitsScreen
import com.example.mystudyapp.ui.screen.learn.ProgramOverviewScreen
import com.example.mystudyapp.ui.screen.learn.UnitLessonsScreen
import com.example.mystudyapp.ui.screen.lesson.LessonScreen
import com.example.mystudyapp.ui.screen.listening.ListeningScreen
import com.example.mystudyapp.ui.screen.pronunciation.PronunciationScreen
import com.example.mystudyapp.ui.screen.quiz.QuizScreen
import com.example.mystudyapp.ui.screen.splash.SplashScreen
import com.example.mystudyapp.ui.screen.video.VideoPlayerScreen
import com.example.mystudyapp.ui.screen.video.VideoScreen
import com.example.mystudyapp.ui.screen.vocabulary.VocabularyScreen
import com.example.mystudyapp.ui.theme.LingoBlue
import com.example.mystudyapp.viewmodel.AuthViewModel
import com.example.mystudyapp.viewmodel.AuthViewModelFactory
import com.example.mystudyapp.viewmodel.ChatbotViewModel
import com.example.mystudyapp.viewmodel.ChatbotViewModelFactory

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory())
) {
    val authUiState by authViewModel.uiState.collectAsStateWithLifecycle()

    val safeNavigate: (String) -> Unit = { route ->
        if (navController.currentDestination?.route != route) {
            if (route.startsWith("program/") || route.startsWith("level/") || route.startsWith("unit/") || route.startsWith("lesson/") || route.startsWith("vocabulary/") || route.startsWith("grammar/") || route.startsWith("listening/") || route.startsWith("game/") || route.startsWith("pronunciation/") || route.startsWith("quiz/") || route.startsWith("video/")) {
                navController.navigate(route)
            } else {
                navController.navigate(route) {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        }
    }

    var isSplashFinished by remember { mutableStateOf(false) }

    Crossfade(
        targetState = isSplashFinished,
        animationSpec = tween(durationMillis = 400),
        label = "SplashCrossfade"
    ) { finished ->
        if (!finished) {
            SplashScreen(
                durationMillis = 2000L,
                onFinish = { isSplashFinished = true }
            )
        } else {
            when (authUiState.authState) {
        is AuthState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = LingoBlue)
            }
        }

        is AuthState.Unauthenticated -> {
            NavHost(navController = navController, startDestination = "login") {
                composable("login") {
                    LoginScreen(
                        onNavigateToRegister = {
                            navController.navigate("register")
                        },
                        viewModel = authViewModel
                    )
                }
                composable("register") {
                    RegisterScreen(
                        onNavigateToLogin = {
                            navController.navigate("login") {
                                popUpTo("register") { inclusive = true }
                            }
                        },
                        viewModel = authViewModel
                    )
                }
            }
        }

        is AuthState.Authenticated -> {
            val user = (authUiState.authState as AuthState.Authenticated).user
            if (!user.isEmailVerified) {
                VerifyEmailScreen(
                    email = user.email ?: "",
                    isChecking = authUiState.isCheckingVerification,
                    isResending = authUiState.isResendingEmail,
                    message = authUiState.verificationMessage,
                    resendSuccessMessage = authUiState.resendSuccessMessage,
                    onCheckVerification = { authViewModel.checkEmailVerification() },
                    onResendEmail = { authViewModel.resendVerificationEmail() },
                    onLogout = { authViewModel.logout() },
                    onClearMessage = { authViewModel.clearVerificationMessages() }
                )
            } else {
                AppUsageTimeTracker()
                val chatbotViewModel: ChatbotViewModel = viewModel(factory = ChatbotViewModelFactory())
                var showChatModal by remember { mutableStateOf(false) }
                var streakPopupResult by remember { mutableStateOf<StreakUpdateResult?>(null) }

                LaunchedEffect(user.uid) {
                    val sdf = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                    val todayStr = sdf.format(java.util.Calendar.getInstance().time)
                    val result = ProgressRepositoryImpl().syncDailyStreakOnAppOpen(user.uid)
                    if (result.newStreak > 0 && !ProgressLocalStore.hasShownStreakPopupToday(user.uid, todayStr)) {
                        ProgressLocalStore.markStreakPopupShownToday(user.uid, todayStr)
                        streakPopupResult = result
                    }
                }

                Box(modifier = Modifier.fillMaxSize()) {
                NavHost(navController = navController, startDestination = "home") {
                composable("home") {
                    HomeScreen(onNavigate = safeNavigate)
                }
                composable("learn") {
                    LearnScreen(onNavigate = safeNavigate)
                }
                composable("video") {
                    VideoScreen(
                        onNavigate = safeNavigate,
                        onVideoClick = { videoId ->
                            navController.navigate("video/$videoId")
                        }
                    )
                }
                composable(
                    route = "video/{videoId}",
                    arguments = listOf(navArgument("videoId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val videoId = backStackEntry.arguments?.getString("videoId") ?: ""
                    VideoPlayerScreen(
                        videoId = videoId,
                        onBackClick = { navController.popBackStack() }
                    )
                }
                composable("dictionary") {
                    DictionaryScreen(onNavigate = safeNavigate)
                }
                composable("practice") {
                    DictionaryScreen(onNavigate = safeNavigate)
                }
                composable("me") {
                    ProfileScreen(onNavigate = safeNavigate)
                }
                composable("profile") {
                    ProfileScreen(onNavigate = safeNavigate)
                }
                composable(
                    route = "program/{programId}",
                    arguments = listOf(navArgument("programId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val programId = backStackEntry.arguments?.getString("programId") ?: ""
                    ProgramOverviewScreen(
                        programId = programId,
                        onBackClick = { navController.popBackStack() },
                        onSelectLevel = { levelId ->
                            navController.navigate("level/$levelId")
                        }
                    )
                }
                composable(
                    route = "level/{levelId}",
                    arguments = listOf(navArgument("levelId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val levelId = backStackEntry.arguments?.getString("levelId") ?: ""
                    LevelUnitsScreen(
                        levelId = levelId,
                        onBackClick = { navController.popBackStack() },
                        onSelectUnit = { unitId ->
                            navController.navigate("unit/$unitId")
                        }
                    )
                }
                composable(
                    route = "unit/{unitId}",
                    arguments = listOf(navArgument("unitId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val unitId = backStackEntry.arguments?.getString("unitId") ?: ""
                    UnitLessonsScreen(
                        unitId = unitId,
                        onBackClick = { navController.popBackStack() },
                        onSelectLesson = { lessonId ->
                            navController.navigate("lesson/$lessonId")
                        }
                    )
                }
                composable(
                    route = "lesson/{lessonId}",
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                    LessonScreen(
                        lessonId = lessonId,
                        onBackClick = { navController.popBackStack() },
                        onNavigateToVocabulary = { navController.navigate("vocabulary/$lessonId") },
                        onNavigateToGrammar = { navController.navigate("grammar/$lessonId") },
                        onNavigateToListening = { navController.navigate("listening/$lessonId") },
                        onNavigateToGame = { navController.navigate("game/$lessonId") },
                        onNavigateToPronunciation = { navController.navigate("game/$lessonId") },
                        onNavigateToQuiz = { navController.navigate("quiz/$lessonId") }
                    )
                }
                composable(
                    route = "vocabulary/{lessonId}",
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                    VocabularyScreen(
                        lessonId = lessonId,
                        onBackToLesson = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(
                    route = "grammar/{lessonId}",
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                    GrammarScreen(
                        lessonId = lessonId,
                        onBackToLesson = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(
                    route = "listening/{lessonId}",
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                    ListeningScreen(
                        lessonId = lessonId,
                        onBackToLesson = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(
                    route = "game/{lessonId}",
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                    GameScreen(
                        lessonId = lessonId,
                        onBackToLesson = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(
                    route = "pronunciation/{lessonId}",
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                    GameScreen(
                        lessonId = lessonId,
                        onBackToLesson = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(
                    route = "quiz/{lessonId}",
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
                    QuizScreen(
                        lessonId = lessonId,
                        onBackToLesson = {
                            navController.popBackStack()
                        }
                    )
                }
            }

            ParrotFloatingMascot(
                modifier = Modifier.align(Alignment.BottomEnd),
                onClick = { showChatModal = true }
            )

            if (showChatModal) {
                ParrotChatModal(
                    viewModel = chatbotViewModel,
                    onDismiss = { showChatModal = false }
                )
            }

            streakPopupResult?.let { result ->
                StreakCelebrationDialog(
                    streak = result.newStreak,
                    wasResetAfterMiss = result.wasResetAfterMiss,
                    onDismiss = { streakPopupResult = null }
                )
            }
        }
    }
}
}
}
}
}
