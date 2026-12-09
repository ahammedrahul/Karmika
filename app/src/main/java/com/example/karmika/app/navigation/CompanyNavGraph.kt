package com.example.karmika.app.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.karmika.feature.company.dashboard.CompanyDashboardScreen
import com.example.karmika.feature.company.navigation.CompanyBottomBar
import com.example.karmika.feature.company.navigation.CompanyTopBar

@Composable
fun CompanyNavGraph(
    onLogout: () -> Unit,
) {
    val navController = rememberNavController()
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route ?: KarmikaRoute.CompanyDashboard.route

    Scaffold(
        topBar = { CompanyTopBar(onNotificationClick = { }) },
        bottomBar = {
            CompanyBottomBar(currentRoute = currentRoute, onNavigateToRoute = { route ->
                navController.navigate(route) {
                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            })
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = KarmikaRoute.CompanyDashboard.route,
            modifier = Modifier.fillMaxSize().padding(innerPadding),
        ) {
            composable(KarmikaRoute.CompanyDashboard.route) { CompanyDashboardScreen() }
            composable("company/requests") { CompanyPlaceholder("Service Requests") }
            composable("company/active_services") { CompanyPlaceholder("Active Services") }
            composable(KarmikaRoute.CompanyWorkers.route) { CompanyPlaceholder("Company Workers") }
            composable(KarmikaRoute.CompanyProfile.route) { CompanyPlaceholder("Company Profile") }
        }
    }
}

@Composable
private fun CompanyPlaceholder(title: String) {
    Column(modifier = Modifier.fillMaxSize()) { Text(text = title) }
}
