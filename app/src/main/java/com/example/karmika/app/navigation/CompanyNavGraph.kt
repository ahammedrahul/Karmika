package com.example.karmika.app.navigation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.karmika.feature.company.dashboard.CompanyDashboardScreen
import com.example.karmika.feature.company.navigation.CompanyBottomBar
import com.example.karmika.feature.company.navigation.CompanyTopBar
import com.example.karmika.feature.company.profile.CompanyGeneralDetailScreen
import com.example.karmika.feature.company.profile.CompanyNotificationsDetailScreen
import com.example.karmika.feature.company.profile.CompanyPreferencesDetailScreen
import com.example.karmika.feature.company.profile.CompanyPrivacyDetailScreen
import com.example.karmika.feature.company.profile.CompanyProfileScreen
import kotlinx.coroutines.launch

@Composable
fun CompanyNavGraph(
    onLogout: () -> Unit,
) {
    val navController = rememberNavController()
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route ?: KarmikaRoute.CompanyDashboard.route

    val tabRoutes = remember {
        listOf(
            KarmikaRoute.CompanyDashboard.route,
            "company/requests",
            "company/active_services",
            KarmikaRoute.CompanyWorkers.route,
            KarmikaRoute.CompanyProfile.route,
        )
    }

    val pagerState = rememberPagerState(initialPage = 0) { tabRoutes.size }
    val coroutineScope = rememberCoroutineScope()

    val isTopLevelRoute = currentRoute in tabRoutes || currentRoute == KarmikaRoute.CompanyDashboard.route
    val activeTabRoute = if (currentRoute in tabRoutes || currentRoute == KarmikaRoute.CompanyDashboard.route) {
        tabRoutes.getOrElse(pagerState.currentPage) { KarmikaRoute.CompanyDashboard.route }
    } else {
        currentRoute
    }

    Scaffold(
        topBar = {
            if (isTopLevelRoute) {
                CompanyTopBar(onNotificationClick = { navController.navigate("company/profile/notifications") })
            }
        },
        bottomBar = {
            if (isTopLevelRoute) {
                CompanyBottomBar(
                    currentRoute = activeTabRoute,
                    onNavigateToRoute = { route ->
                        val targetIndex = tabRoutes.indexOf(route)
                        if (targetIndex != -1) {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(targetIndex)
                            }
                        }
                        if (currentRoute !in tabRoutes) {
                            navController.navigate(KarmikaRoute.CompanyDashboard.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = KarmikaRoute.CompanyDashboard.route,
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(300, easing = FastOutSlowInEasing),
                ) + fadeIn(animationSpec = tween(300))
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> -fullWidth },
                    animationSpec = tween(300, easing = FastOutSlowInEasing),
                ) + fadeOut(animationSpec = tween(300))
            },
            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> -fullWidth },
                    animationSpec = tween(300, easing = FastOutSlowInEasing),
                ) + fadeIn(animationSpec = tween(300))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(300, easing = FastOutSlowInEasing),
                ) + fadeOut(animationSpec = tween(300))
            },
        ) {
            // Main Bottom Bar Pager (Dashboard, Requests, Active Services, Workers, Profile)
            composable(KarmikaRoute.CompanyDashboard.route) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                ) { page ->
                    when (page) {
                        0 -> CompanyDashboardScreen()
                        1 -> CompanyPlaceholder("Service Requests")
                        2 -> CompanyPlaceholder("Active Services")
                        3 -> CompanyPlaceholder("Company Workers")
                        4 -> CompanyProfileScreen(
                            onGeneralClick = { navController.navigate("company/profile/general") },
                            onNotificationsClick = { navController.navigate("company/profile/notifications") },
                            onPrivacyClick = { navController.navigate("company/profile/privacy") },
                            onPreferencesClick = { navController.navigate("company/profile/preferences") },
                        )
                    }
                }
            }

            // Individual Top-Level Route Aliases (to ensure deep linking works)
            composable("company/requests") {
                CompanyPlaceholder("Service Requests")
            }
            composable("company/active_services") {
                CompanyPlaceholder("Active Services")
            }
            composable(KarmikaRoute.CompanyWorkers.route) {
                CompanyPlaceholder("Company Workers")
            }
            composable(KarmikaRoute.CompanyProfile.route) {
                CompanyProfileScreen(
                    onGeneralClick = { navController.navigate("company/profile/general") },
                    onNotificationsClick = { navController.navigate("company/profile/notifications") },
                    onPrivacyClick = { navController.navigate("company/profile/privacy") },
                    onPreferencesClick = { navController.navigate("company/profile/preferences") },
                )
            }

            // Sub-pages / detail interfaces for Profile Cards
            composable("company/profile/general") {
                CompanyGeneralDetailScreen(onBackClick = { navController.popBackStack() })
            }
            composable("company/profile/notifications") {
                CompanyNotificationsDetailScreen(onBackClick = { navController.popBackStack() })
            }
            composable("company/profile/privacy") {
                CompanyPrivacyDetailScreen(onBackClick = { navController.popBackStack() })
            }
            composable("company/profile/preferences") {
                CompanyPreferencesDetailScreen(onBackClick = { navController.popBackStack() })
            }
        }
    }
}

@Composable
private fun CompanyPlaceholder(title: String) {
    Column(modifier = Modifier.fillMaxSize()) { Text(text = title) }
}
