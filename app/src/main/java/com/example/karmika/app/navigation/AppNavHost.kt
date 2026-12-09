package com.example.karmika.app.navigation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable

import com.example.karmika.core.common.model.UserRole
import com.example.karmika.core.data.session.UserSession
import com.example.karmika.feature.splash.SplashScreen
import com.example.karmika.feature.auth.forgot_password.ForgotPasswordScreen
import com.example.karmika.feature.auth.login.LoginScreen
import com.example.karmika.feature.auth.login.LoginViewModel
import com.example.karmika.feature.auth.register.RegisterScreen
import com.example.karmika.feature.auth.register.RegisterViewModel
import com.example.karmika.feature.auth.onboarding.common.OnboardingRoleScreen
import com.example.karmika.feature.auth.onboarding.common.profile.ProfileStepScreen
import com.example.karmika.feature.auth.onboarding.common.profile.ProfileStepViewModel
import com.example.karmika.feature.auth.onboarding.customer.CustomerOnboardingScreen
import com.example.karmika.feature.auth.onboarding.customer.CustomerOnboardingViewModel
import com.example.karmika.feature.auth.onboarding.worker.WorkerOnboardingScreen
import com.example.karmika.feature.auth.onboarding.worker.WorkerOnboardingViewModel
import com.example.karmika.feature.auth.onboarding.company.CompanyOnboardingScreen
import com.example.karmika.app.navigation.CustomerNavGraph
import com.example.karmika.app.navigation.CompanyNavGraph

@Composable
fun AppNavHost(
    userSession: UserSession = hiltViewModel<AppNavViewModel>().userSession
) {
    val navController = rememberNavController()
    val appNavViewModel: AppNavViewModel = hiltViewModel()
    val sessionState by userSession.currentUser.collectAsState()
    val isLoggedIn = !sessionState.token.isNullOrBlank()

    NavHost(
        navController = navController,
        startDestination = KarmikaRoute.Splash.route,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> fullWidth },
                animationSpec = tween(300, easing = FastOutSlowInEasing)
            ) + fadeIn(animationSpec = tween(300))
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> -fullWidth },
                animationSpec = tween(300, easing = FastOutSlowInEasing)
            ) + fadeOut(animationSpec = tween(300))
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> -fullWidth },
                animationSpec = tween(300, easing = FastOutSlowInEasing)
            ) + fadeIn(animationSpec = tween(300))
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> fullWidth },
                animationSpec = tween(300, easing = FastOutSlowInEasing)
            ) + fadeOut(animationSpec = tween(300))
        }
    ) {

        // Splash
        composable(KarmikaRoute.Splash.route) {
            SplashScreen(
                isLoggedIn = isLoggedIn,
                onNavigateToHome = {
                    appNavViewModel.refreshOnboardingStatus {
                        val latestUser = userSession.currentUser.value
                        val destination = if (latestUser.onboardingCompleted) {
                            when (latestUser.role?.lowercase()) {
                                "worker" -> KarmikaRoute.WorkerHome.route
                                "company" -> KarmikaRoute.CompanyDashboard.route
                                else -> KarmikaRoute.CustomerApp.route
                            }
                        } else {
                            when (latestUser.role?.lowercase()) {
                                "worker" -> KarmikaRoute.WorkerOnboarding.route
                                "company" -> KarmikaRoute.CompanyOnboarding.route
                                else -> KarmikaRoute.Onboarding.route
                            }
                        }
                        navController.navigate(destination) {
                            popUpTo(KarmikaRoute.Splash.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(KarmikaRoute.Login.route) {
                        popUpTo(KarmikaRoute.Splash.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        // Login
        composable(KarmikaRoute.Login.route) {
            val viewModel: LoginViewModel = hiltViewModel()

            LoginScreen(
                viewModel = viewModel,
                onRegisterClick = {
                    navController.navigate(KarmikaRoute.Register.route) {
                        launchSingleTop = true
                    }
                },
                onForgotPasswordClick = {
                    navController.navigate(KarmikaRoute.ForgotPassword.route)
                },
                onLoginSuccess = {
                    val latestUser = userSession.currentUser.value
                    val role = latestUser.role
                    val destination = if (latestUser.onboardingCompleted) {
                        when (role?.lowercase()) {
                            "worker" -> KarmikaRoute.WorkerHome.route
                            "company" -> KarmikaRoute.CompanyDashboard.route
                            else -> KarmikaRoute.CustomerApp.route
                        }
                    } else {
                        when (role?.lowercase()) {
                            "worker" -> KarmikaRoute.WorkerOnboarding.route
                            "company" -> KarmikaRoute.CompanyOnboarding.route
                            else -> KarmikaRoute.Onboarding.route
                        }
                    }
                    navController.navigate(destination) {
                        popUpTo(KarmikaRoute.Login.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        // Forgot Password
        composable(KarmikaRoute.ForgotPassword.route) {
            ForgotPasswordScreen(
                onBackToSignInClick = {
                    navController.popBackStack()
                }
            )
        }

        // Register
        composable(KarmikaRoute.Register.route) {
            val viewModel: RegisterViewModel = hiltViewModel()

            RegisterScreen(
                viewModel = viewModel,
                onLoginClick = {
                    navController.navigateToLoginFromRegister()
                },
                onRegistrationSuccess = {
                    navController.navigateToOnboardingFromRegister()
                }
            )
        }

        // Role selection
        composable(KarmikaRoute.Onboarding.route) {
            OnboardingRoleScreen(
                onBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(KarmikaRoute.Login.route) {
                            popUpTo(KarmikaRoute.Onboarding.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                },
                onContinue = { selectedRole ->
                    userSession.updateUser(role = selectedRole.name.lowercase())
                    when (selectedRole) {
                        UserRole.HOUSEHOLD -> {
                            navController.navigate(
                                KarmikaRoute.ProfileStep.route
                            )
                        }
                        UserRole.WORKER -> {
                            navController.navigate(
                                KarmikaRoute.WorkerOnboarding.route
                            )
                        }
                        UserRole.COMPANY,
                        UserRole.ORGANIZATION -> {
                            navController.navigate(
                                KarmikaRoute.CompanyOnboarding.route
                            )
                        }
                    }
                }
            )
        }

        // Common profile step
        composable(KarmikaRoute.ProfileStep.route) {
            val viewModel: ProfileStepViewModel = hiltViewModel()

            ProfileStepScreen(
                viewModel = viewModel,
                onBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(KarmikaRoute.Onboarding.route) {
                            launchSingleTop = true
                        }
                    }
                },
                onContinue = {
                    navController.navigate(
                        KarmikaRoute.CustomerOnboarding.route
                    )
                }
            )
        }

        // Customer onboarding
        composable(KarmikaRoute.CustomerOnboarding.route) {
            val viewModel: CustomerOnboardingViewModel = hiltViewModel()

            CustomerOnboardingScreen(
                viewModel = viewModel,
                onBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(KarmikaRoute.ProfileStep.route) {
                            launchSingleTop = true
                        }
                    }
                },
                onContinue = {
                    navController.navigate(
                        KarmikaRoute.CustomerApp.route
                    ) {
                        popUpTo(
                            KarmikaRoute.CustomerOnboarding.route
                        ) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // Customer application
        composable(KarmikaRoute.CustomerApp.route) {
            CustomerNavGraph(
                onLogout = {
                    userSession.clear()
                    navController.navigateToLoginFromCustomer()
                }
            )
        }

        // Worker onboarding
        composable(KarmikaRoute.WorkerOnboarding.route) {
            val viewModel: WorkerOnboardingViewModel = hiltViewModel()

            WorkerOnboardingScreen(
                viewModel = viewModel,
                onBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(KarmikaRoute.Onboarding.route) {
                            launchSingleTop = true
                        }
                    }
                },
                onContinue = {
                    navController.navigate(
                        KarmikaRoute.WorkerHome.route
                    ) {
                        popUpTo(
                            KarmikaRoute.WorkerOnboarding.route
                        ) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // Worker application main graph
        composable(KarmikaRoute.WorkerHome.route) {
            WorkerNavGraph(
                onLogout = {
                    userSession.clear()
                    navController.navigateToLoginFromWorker()
                }
            )
        }

        // Company routes
        composable(KarmikaRoute.CompanyOnboarding.route) {
            CompanyOnboardingScreen(
                onBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(KarmikaRoute.Onboarding.route) {
                            popUpTo(KarmikaRoute.Onboarding.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                },
                onComplete = {
                    navController.navigate(KarmikaRoute.CompanyDashboard.route) {
                        popUpTo(KarmikaRoute.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(KarmikaRoute.CompanyDashboard.route) {
            CompanyNavGraph(onLogout = {
                userSession.clear()
                navController.navigateToLoginFromCompany()
            })
        }

        // Other routes
        composable(KarmikaRoute.Otp.route) {
            Text(text = "OTP Screen")
        }

        composable(KarmikaRoute.AdminDashboard.route) {
            Text(text = "Admin Dashboard")
        }

        composable(KarmikaRoute.SuperAdminDashboard.route) {
            Text(text = "Super Admin Dashboard")
        }
    }
}

private fun NavHostController.navigateToLoginFromRegister() {
    navigate(KarmikaRoute.Login.route) {
        popUpTo(KarmikaRoute.Register.route) {
            inclusive = true
        }
        launchSingleTop = true
    }
}

private fun NavHostController.navigateToOnboardingFromRegister() {
    navigate(KarmikaRoute.Onboarding.route) {
        popUpTo(KarmikaRoute.Register.route) {
            inclusive = true
        }
        launchSingleTop = true
    }
}



private fun NavHostController.navigateToLoginFromCustomer() {
    navigate(KarmikaRoute.Login.route) {
        popUpTo(KarmikaRoute.CustomerApp.route) {
            inclusive = true
        }
        launchSingleTop = true
    }
}

private fun NavHostController.navigateToLoginFromCompany() {
    navigate(KarmikaRoute.Login.route) {
        popUpTo(KarmikaRoute.CompanyDashboard.route) { inclusive = true }
        launchSingleTop = true
    }
}

private fun NavHostController.navigateToLoginFromWorker() {
    navigate(KarmikaRoute.Login.route) {
        popUpTo(KarmikaRoute.WorkerHome.route) {
            inclusive = true
        }
        launchSingleTop = true
    }
}
