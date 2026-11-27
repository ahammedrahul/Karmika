package com.example.karmika.feature.customer.profile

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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.HeadsetMic
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.karmika.feature.customer.profile.components.ProfileHeader
import com.example.karmika.feature.customer.profile.components.ProfileLogoutButton
import com.example.karmika.feature.customer.profile.components.ProfileMenuItemData
import com.example.karmika.feature.customer.profile.components.ProfileMenuSection

@Composable
fun CustomerProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: CustomerProfileViewModel = hiltViewModel(),
    onEditProfileClick: () -> Unit = {},
    onFavoriteCompaniesClick: () -> Unit = {},
    onPaymentClick: () -> Unit = {},
    onReviewsClick: () -> Unit = {},
    onSecurityClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
    onTermsConditionsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onAccountSettingsClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onHelpSupportClick: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val screenBg = Color(0xFFF7FBF9)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(screenBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(top = 10.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        // ---------------------------------------------------------
        // SECTION TITLE & SUBTITLE
        // ---------------------------------------------------------
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(1.dp)
        ) {
            Text(
                text = "My Profile",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 19.sp
                ),
                color = Color(0xFF0F172A)
            )

            Text(
                text = "Manage your account and preferences",
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                color = Color(0xFF64748B)
            )
        }

        // ---------------------------------------------------------
        // PROFILE HEADER CARD (DYNAMIC DATA FROM SESSION)
        // ---------------------------------------------------------
        ProfileHeader(
            fullName = uiState.fullName.ifBlank { "User" },
            email = uiState.email.ifBlank { "No email provided" },
            phone = uiState.phone.ifBlank { "No phone number" },
            location = uiState.location.ifBlank { "Location not set" },
            onEditProfileClick = onEditProfileClick
        )

        // ---------------------------------------------------------
        // SAVED
        // ---------------------------------------------------------
        ProfileMenuSection(
            sectionTitle = "Saved",
            items = listOf(
                ProfileMenuItemData(
                    icon = Icons.Rounded.Apartment,
                    title = "Saved Companies",
                    subtitle = "View and manage favorite companies",
                    iconTint = Color(0xFF8B5CF6),
                    iconBgColor = Color(0xFFF3E8FF),
                    onClick = onFavoriteCompaniesClick
                )
            )
        )

        // ---------------------------------------------------------
        // PAYMENT & REVIEWS
        // ---------------------------------------------------------
        ProfileMenuSection(
            sectionTitle = "Payment & Reviews",
            items = listOf(
                ProfileMenuItemData(
                    icon = Icons.Rounded.CreditCard,
                    title = "Payment Methods",
                    subtitle = "Manage your payment methods, view history and invoices",
                    iconTint = Color(0xFF10B981),
                    iconBgColor = Color(0xFFD1FAE5),
                    onClick = onPaymentClick
                ),
                ProfileMenuItemData(
                    icon = Icons.Rounded.Star,
                    title = "Reviews",
                    subtitle = "View and manage your service reviews and ratings",
                    iconTint = Color(0xFFF59E0B),
                    iconBgColor = Color(0xFFFEF3C7),
                    onClick = onReviewsClick
                )
            )
        )

        // ---------------------------------------------------------
        // APP SETTINGS
        // ---------------------------------------------------------
        ProfileMenuSection(
            sectionTitle = "App Settings",
            items = listOf(
                ProfileMenuItemData(
                    icon = Icons.Rounded.Person,
                    title = "Account Settings",
                    subtitle = "Update profile details, preferences and account status",
                    iconTint = Color(0xFF0D6338),
                    iconBgColor = Color(0xFFEAF5EF),
                    onClick = onAccountSettingsClick
                ),
                ProfileMenuItemData(
                    icon = Icons.Rounded.Settings,
                    title = "App Preferences",
                    subtitle = "Language, theme, location and privacy settings",
                    iconTint = Color(0xFF3B82F6),
                    iconBgColor = Color(0xFFDBEAFE),
                    onClick = onSettingsClick
                ),
                ProfileMenuItemData(
                    icon = Icons.Rounded.Notifications,
                    title = "Notifications",
                    subtitle = "Manage notification alerts and preferences",
                    iconTint = Color(0xFFEC4899),
                    iconBgColor = Color(0xFFFCE7F3),
                    onClick = onNotificationsClick
                ),
                ProfileMenuItemData(
                    icon = Icons.Rounded.HeadsetMic,
                    title = "Help & Support",
                    subtitle = "FAQs, contact support, terms & policies",
                    iconTint = Color(0xFF0D6338),
                    iconBgColor = Color(0xFFEAF5EF),
                    onClick = onHelpSupportClick
                )
            )
        )

        // ---------------------------------------------------------
        // SECURITY & ACCOUNT
        // ---------------------------------------------------------
        ProfileMenuSection(
            sectionTitle = "Security & Account",
            items = listOf(
                ProfileMenuItemData(
                    icon = Icons.Rounded.Lock,
                    title = "Account Security",
                    subtitle = "Change password, update email/phone, manage account settings",
                    iconTint = Color(0xFFF59E0B),
                    iconBgColor = Color(0xFFFEF3C7),
                    onClick = onSecurityClick
                ),
                ProfileMenuItemData(
                    icon = Icons.Rounded.PrivacyTip,
                    title = "Privacy Policy",
                    subtitle = "Read our data privacy policy and practices",
                    iconTint = Color(0xFF3B82F6),
                    iconBgColor = Color(0xFFDBEAFE),
                    onClick = onPrivacyPolicyClick
                ),
                ProfileMenuItemData(
                    icon = Icons.Rounded.Gavel,
                    title = "Terms & Conditions",
                    subtitle = "Read terms of service and user agreements",
                    iconTint = Color(0xFF8B5CF6),
                    iconBgColor = Color(0xFFF3E8FF),
                    onClick = onTermsConditionsClick
                )
            )
        )

        // ---------------------------------------------------------
        // LOGOUT BUTTON & CONFIRMATION DIALOG
        // ---------------------------------------------------------
        Spacer(modifier = Modifier.height(2.dp))

        var showLogoutDialog by remember { mutableStateOf(false) }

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
    }
}
