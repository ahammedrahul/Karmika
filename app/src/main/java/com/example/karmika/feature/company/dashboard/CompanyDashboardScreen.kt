package com.example.karmika.feature.company.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.karmika.feature.company.dashboard.components.CompanyDashboardMetricCard
import com.example.karmika.feature.company.dashboard.components.NewServiceRequestsCard
import com.example.karmika.feature.company.dashboard.components.companyDashboardMetrics

@Composable
fun CompanyDashboardScreen(
    modifier: Modifier = Modifier,
    newRequests: Int = 0,
    pendingAssignment: Int = 0,
    activeServices: Int = 0,
    completedServices: Int = 0,
    availableWorkers: Int = 0,
) {
    val metrics = companyDashboardMetrics(
        newRequests = newRequests,
        pendingAssignment = pendingAssignment,
        activeServices = activeServices,
        completedServices = completedServices,
        availableWorkers = availableWorkers,
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(
            count = metrics.size,
            span = { index -> GridItemSpan(if (index == metrics.lastIndex) maxLineSpan else 1) },
        ) { index ->
            CompanyDashboardMetricCard(metrics[index])
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            NewServiceRequestsCard(requestCount = newRequests)
        }
    }
}
