package com.example.karmika.feature.worker.notification

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CurrencyRupee
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.StarRate
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun WorkerNotificationScreen(
    onBack: () -> Unit,
    viewModel: WorkerNotificationViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.markAllAsRead()
    }

    val categories = listOf("All", "Jobs", "Payments", "Reviews", "Account", "System")

    val filteredNotifications = when (uiState.selectedCategory) {
        "Jobs" -> uiState.notifications.filter { it.type == WorkerNotificationType.JOB_ASSIGNED }
        "Payments" -> uiState.notifications.filter { it.type == WorkerNotificationType.PAYMENT }
        "System" -> uiState.notifications.filter { it.type == WorkerNotificationType.SYSTEM }
        else -> uiState.notifications
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
    ) {
        // TOP HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 8.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF0F172A)
                )
            }

            Text(
                text = "Notifications",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFE2E8F0))

        // CATEGORY FILTER TABS BAR
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                categories.forEach { category ->
                    val isSelected = uiState.selectedCategory == category
                    val count = when (category) {
                        "Jobs" -> uiState.notifications.count { it.type == WorkerNotificationType.JOB_ASSIGNED }
                        "Payments" -> uiState.notifications.count { it.type == WorkerNotificationType.PAYMENT }
                        "System" -> uiState.notifications.count { it.type == WorkerNotificationType.SYSTEM }
                        "All" -> uiState.notifications.size
                        else -> 0
                    }

                    Surface(
                        modifier = Modifier.clickable { viewModel.onCategorySelected(category) },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) Color(0xFFDCFCE7) else Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = category,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color(0xFF059669) else Color(0xFF475569)
                            )

                            if (count > 0) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSelected) Color(0xFF059669) else Color(0xFFE2E8F0)
                                ) {
                                    Text(
                                        text = count.toString(),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else Color(0xFF475569),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFE2E8F0))

        // NOTIFICATIONS LIST / EMPTY STATE
        if (filteredNotifications.isEmpty()) {
            val (emptyIcon, emptyTitle, emptySubtitle) = when (uiState.selectedCategory) {
                "Jobs" -> Triple(Icons.Outlined.WorkOutline, "No job notifications yet", "New job assignments will appear here.")
                "Payments" -> Triple(Icons.Outlined.CurrencyRupee, "No payment notifications yet", "Payouts and earnings updates will appear here.")
                "Reviews" -> Triple(Icons.Outlined.StarRate, "No reviews received yet", "Customer ratings and reviews will appear here.")
                "Account" -> Triple(Icons.Outlined.Person, "No account updates yet", "Profile and account updates will appear here.")
                "System" -> Triple(Icons.Outlined.CheckCircle, "No system notifications", "System announcements and verifications will appear here.")
                else -> Triple(Icons.Outlined.Notifications, "No notifications yet", "We'll notify you when new jobs or updates arrive.")
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = emptyIcon,
                        contentDescription = null,
                        tint = Color(0xFF94A3B8),
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = emptyTitle,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF334155)
                    )
                    Text(
                        text = emptySubtitle,
                        fontSize = 13.sp,
                        color = Color(0xFF64748B)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredNotifications) { item ->
                    NotificationCard(item = item)
                }
            }
        }
    }
}

@Composable
private fun NotificationCard(item: WorkerNotificationItem) {
    val icon = when (item.type) {
        WorkerNotificationType.JOB_ASSIGNED -> Icons.Outlined.WorkOutline
        WorkerNotificationType.PAYMENT -> Icons.Outlined.CurrencyRupee
        WorkerNotificationType.REMINDER -> Icons.Outlined.Notifications
        WorkerNotificationType.SYSTEM -> Icons.Outlined.CheckCircle
    }

    val iconTint = when (item.type) {
        WorkerNotificationType.JOB_ASSIGNED -> Color(0xFF0284C7)
        WorkerNotificationType.PAYMENT -> Color(0xFF059669)
        WorkerNotificationType.REMINDER -> Color(0xFFD97706)
        WorkerNotificationType.SYSTEM -> Color(0xFF7C3AED)
    }

    val iconBg = when (item.type) {
        WorkerNotificationType.JOB_ASSIGNED -> Color(0xFFE0F2FE)
        WorkerNotificationType.PAYMENT -> Color(0xFFDCFCE7)
        WorkerNotificationType.REMINDER -> Color(0xFFFEF3C7)
        WorkerNotificationType.SYSTEM -> Color(0xFFF3E8FF)
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                    Text(
                        text = item.time,
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )
                }

                Text(
                    text = item.message,
                    fontSize = 13.sp,
                    color = Color(0xFF475569),
                    lineHeight = 18.sp
                )
            }
        }
    }
}
