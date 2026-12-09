package com.example.karmika.feature.company.dashboard.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal data class CompanyDashboardMetric(
    val title: String,
    val value: Int,
    val subtitle: String,
    val icon: ImageVector,
    val accent: Color,
    val iconBackground: Color,
)

internal fun companyDashboardMetrics(
    newRequests: Int,
    pendingAssignment: Int,
    activeServices: Int,
    completedServices: Int,
    availableWorkers: Int,
) = listOf(
    CompanyDashboardMetric("NEW REQUESTS", newRequests, "Action Required", Icons.Default.Description, Color(0xFF00A86B), Color(0xFFE9FBF3)),
    CompanyDashboardMetric("PENDING ASSIGNMENT", pendingAssignment, "Needs attention", Icons.Default.Schedule, Color(0xFFFF5B16), Color(0xFFFFF3E9)),
    CompanyDashboardMetric("ACTIVE SERVICES", activeServices, "In progress", Icons.Default.Build, Color(0xFF2563EB), Color(0xFFEEF4FF)),
    CompanyDashboardMetric("COMPLETED SERVICES", completedServices, "Overall", Icons.Default.CheckCircle, Color(0xFF00A86B), Color(0xFFE9FBF3)),
    CompanyDashboardMetric("AVAILABLE WORKERS", availableWorkers, "Ready for dispatch", Icons.Default.Groups, Color(0xFF2563EB), Color(0xFFF0F4F8)),
)

@Composable
internal fun CompanyDashboardMetricCard(
    metric: CompanyDashboardMetric,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth().height(84.dp),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, Color(0xFFE8EDF3)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .background(metric.iconBackground, RoundedCornerShape(11.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(metric.icon, contentDescription = null, tint = metric.accent, modifier = Modifier.size(18.dp))
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(metric.title, color = Color(0xFF53657A), fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1)
                Text(metric.value.toString(), color = Color(0xFF52657B), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Text(metric.subtitle, color = Color(0xFF49627F), fontSize = 12.sp, maxLines = 1)
            }
        }
    }
}
