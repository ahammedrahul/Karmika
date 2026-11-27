package com.example.karmika.feature.worker.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.StarRate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.karmika.core.ui.designsystem.KarmikaDimensions
import com.example.karmika.feature.customer.profile.components.ProfileLogoutButton
import com.example.karmika.feature.worker.profile.components.WorkerProfileCompletionCard
import com.example.karmika.feature.worker.profile.components.WorkerProfileHeader
import com.example.karmika.feature.worker.profile.components.WorkerProfileMenuItem

@Composable
fun WorkerProfileScreen(
    viewModel: WorkerProfileViewModel = hiltViewModel(),
    onVerificationClick: () -> Unit = {},
    onDocumentsClick: () -> Unit = {},
    onReviewsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onHelpSupportClick: () -> Unit = {},
    onLogout: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    var showLogoutDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .verticalScroll(scrollState)
            .padding(horizontal = KarmikaDimensions.ScreenHorizontalPadding, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Profile Header Card
        WorkerProfileHeader(
            fullName = uiState.fullName,
            role = uiState.role,
            rating = uiState.rating,
            reviewCount = uiState.reviewCount,
            jobsDone = uiState.jobsDone,
            totalEarnings = uiState.totalEarnings,
            onTimePercentage = uiState.onTimePercentage,
            isVerified = uiState.isVerified,
            onProfileClick = onVerificationClick
        )

        // 2. Profile Completion Card
        WorkerProfileCompletionCard(
            completionPercentage = uiState.profileCompletion,
            onClick = onVerificationClick
        )

        // 3. Account Section
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Account",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                modifier = Modifier.padding(start = 4.dp)
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    WorkerProfileMenuItem(
                        icon = Icons.Outlined.Security,
                        title = "Verification",
                        badgeText = "Verified",
                        onClick = onVerificationClick
                    )
                    HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFF1F5F9))
                    WorkerProfileMenuItem(
                        icon = Icons.Outlined.Description,
                        title = "Documents",
                        subtitle = "Manage your ID and other documents",
                        onClick = onDocumentsClick
                    )
                    HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFF1F5F9))
                    WorkerProfileMenuItem(
                        icon = Icons.Outlined.StarRate,
                        title = "Reviews",
                        subtitle = "See what customers say about you",
                        onClick = onReviewsClick
                    )
                }
            }
        }

        // 4. More Section
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "More",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                modifier = Modifier.padding(start = 4.dp)
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    WorkerProfileMenuItem(
                        icon = Icons.Outlined.Settings,
                        title = "Settings",
                        subtitle = "App preferences, notifications and privacy",
                        onClick = onSettingsClick
                    )
                    HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFF1F5F9))
                    WorkerProfileMenuItem(
                        icon = Icons.Outlined.HelpOutline,
                        title = "Help & Support",
                        subtitle = "Get help, contact support or view FAQs",
                        onClick = onHelpSupportClick
                    )
                }
            }
        }

        // 5. Logout Button & Confirmation Dialog
        Spacer(modifier = Modifier.height(4.dp))

        ProfileLogoutButton(
            onLogoutClick = { showLogoutDialog = true }
        )

        if (showLogoutDialog) {
            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Logout,
                        contentDescription = null,
                        tint = Color(0xFFEF4444),
                        modifier = Modifier.size(28.dp)
                    )
                },
                title = {
                    Text(
                        text = "Logout",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF0F172A)
                    )
                },
                text = {
                    Text(
                        text = "Are you sure you want to log out of your account?",
                        fontSize = 14.sp,
                        color = Color(0xFF64748B)
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            showLogoutDialog = false
                            viewModel.logout()
                            onLogout()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFEF4444),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(text = "Logout", fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    OutlinedButton(
                        onClick = { showLogoutDialog = false },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                    ) {
                        Text(text = "Cancel", color = Color(0xFF475569))
                    }
                },
                containerColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
