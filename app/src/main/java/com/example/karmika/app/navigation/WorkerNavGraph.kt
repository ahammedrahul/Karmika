package com.example.karmika.app.navigation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.karmika.feature.worker.earnings.WorkerEarningsScreen
import com.example.karmika.feature.worker.home.WorkerHomeScreen
import com.example.karmika.feature.worker.jobs.WorkerJobsScreen
import com.example.karmika.feature.worker.navigation.WorkerBottomBar
import com.example.karmika.feature.worker.navigation.WorkerTopBar
import com.example.karmika.feature.worker.notification.WorkerNotificationScreen
import com.example.karmika.feature.worker.profile.WorkerProfileScreen
import kotlinx.coroutines.launch

@Composable
fun WorkerNavGraph(
    onLogout: () -> Unit = {},
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: KarmikaRoute.WorkerHome.route

    val isFullScreenRoute = currentRoute == KarmikaRoute.WorkerNotifications.route

    val pagerState = rememberPagerState(initialPage = 0) { 4 }
    val coroutineScope = rememberCoroutineScope()

    val activeTabRoute = when (pagerState.currentPage) {
        0 -> KarmikaRoute.WorkerHome.route
        1 -> KarmikaRoute.WorkerJobs.route
        2 -> KarmikaRoute.WorkerEarnings.route
        3 -> KarmikaRoute.WorkerProfile.route
        else -> currentRoute
    }

    Scaffold(
        topBar = {
            if (!isFullScreenRoute) {
                WorkerTopBar(
                    onNotificationClick = {
                        navController.navigate(KarmikaRoute.WorkerNotifications.route)
                    }
                )
            }
        },
        bottomBar = {
            if (!isFullScreenRoute) {
                WorkerBottomBar(
                    currentRoute = activeTabRoute,
                    onNavigateToRoute = { targetRoute ->
                        val page = when (targetRoute) {
                            KarmikaRoute.WorkerHome.route -> 0
                            KarmikaRoute.WorkerJobs.route -> 1
                            KarmikaRoute.WorkerEarnings.route -> 2
                            KarmikaRoute.WorkerProfile.route -> 3
                            else -> 0
                        }
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(page)
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = KarmikaRoute.WorkerHome.route,
            modifier = Modifier.padding(innerPadding),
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
            composable(KarmikaRoute.WorkerHome.route) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    when (page) {
                        0 -> WorkerHomeScreen(
                            onExploreJobs = {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(1)
                                }
                            }
                        )
                        1 -> WorkerJobsScreen()
                        2 -> WorkerEarningsScreen()
                        3 -> WorkerProfileScreen(onLogout = onLogout)
                    }
                }
            }

            composable(KarmikaRoute.WorkerNotifications.route) {
                WorkerNotificationScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
