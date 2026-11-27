package com.example.karmika.feature.worker.home.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CurrencyRupee
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.karmika.feature.worker.home.WorkerHomeUiState
import java.util.Locale

@Composable
fun WorkerHomeStatsRow(
    state: WorkerHomeUiState,
    modifier: Modifier = Modifier,
    onAssignedJobsClick: () -> Unit = {},
    onAvailableJobsClick: () -> Unit = {},
    onWithdrawClick: () -> Unit = {},
    onRatingClick: () -> Unit = {}
) {
    val locale = remember { Locale.getDefault() }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Row 1: Assigned Jobs & Available Jobs
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatCard(
                title = "Assigned Jobs",
                value = state.assignedJobsCount.toString(),
                subtitle = "${state.pendingJobsCount} pending • ${state.ongoingJobsCount} ongoing",
                icon = Icons.Outlined.WorkOutline,
                iconTint = Color(0xFF0284C7),
                iconBg = Color(0xFFE0F2FE),
                onClick = onAssignedJobsClick,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = "Available Jobs",
                value = state.availableJobsCount.toString(),
                subtitle = "Open opportunities",
                icon = Icons.Outlined.CalendarMonth,
                iconTint = Color(0xFF059669),
                iconBg = Color(0xFFDCFCE7),
                onClick = onAvailableJobsClick,
                modifier = Modifier.weight(1f)
            )
        }

        // Row 2: Available to Withdraw & Average Rating
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatCard(
                title = "Available to Withdraw",
                value = state.availableToWithdraw,
                subtitle = "Earned This Month: ${state.earnedThisMonth}",
                icon = Icons.Outlined.CurrencyRupee,
                iconTint = Color(0xFF7C3AED),
                iconBg = Color(0xFFF3E8FF),
                onClick = onWithdrawClick,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = "Average Rating",
                value = String.format(locale, "%.1f", state.averageRating),
                subtitle = "Based on ${state.reviewCount} reviews",
                icon = Icons.Outlined.Star,
                iconTint = Color(0xFFD97706),
                iconBg = Color(0xFFFEF3C7),
                onClick = onRatingClick,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    subtitle: String,
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        shadowElevation = 0.5.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(iconBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(13.dp)
                        )
                    }

                    Text(
                        text = title,
                        fontSize = 11.sp,
                        color = Color(0xFF64748B),
                        fontWeight = FontWeight.Medium,
                        maxLines = 1
                    )
                }

                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(16.dp)
                )
            }

            Text(
                text = value,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                modifier = Modifier.padding(top = 2.dp)
            )

            Text(
                text = subtitle,
                fontSize = 9.5.sp,
                color = Color(0xFF64748B),
                maxLines = 1
            )
        }
    }
}
