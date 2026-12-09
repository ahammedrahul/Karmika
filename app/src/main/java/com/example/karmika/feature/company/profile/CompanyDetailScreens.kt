package com.example.karmika.feature.company.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CompanyGeneralDetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    CompanySettingsDetailPage(
        modifier = modifier,
        title = "General Settings",
        subtitle = "Basic information, working hours & contact details",
        icon = Icons.Outlined.Info,
        iconBgColor = Color(0xFFEFF6FF),
        iconTintColor = Color(0xFF2563EB),
        onBackClick = onBackClick,
    ) {
        DetailSectionHeader(title = "Company Info")
        DetailSettingItem(title = "Legal Business Name", value = "Karmika Services Cooperative")
        DetailSettingItem(title = "Registration Number", value = "COOP-8842-PB-2022")
        DetailSettingItem(title = "Business Category", value = "Labour & Construction Cooperative")

        Spacer(modifier = Modifier.height(16.dp))

        DetailSectionHeader(title = "Working Hours")
        DetailSettingItem(title = "Monday - Friday", value = "8:00 AM - 7:00 PM")
        DetailSettingItem(title = "Saturday", value = "9:00 AM - 5:00 PM")
        DetailSettingItem(title = "Sunday", value = "Closed (Emergency only)")

        Spacer(modifier = Modifier.height(16.dp))

        DetailSectionHeader(title = "Contact Information")
        DetailSettingItem(title = "Official Email", value = "contact@karmika-coop.org")
        DetailSettingItem(title = "Support Helpline", value = "+91 172 8842 100")
        DetailSettingItem(title = "Headquarters", value = "Sector 17, Chandigarh, Punjab 160017")
    }
}

@Composable
fun CompanyNotificationsDetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var pushAlerts by remember { mutableStateOf(value = true) }
    var emailReports by remember { mutableStateOf(value = true) }
    var smsAlerts by remember { mutableStateOf(value = false) }
    var workerCheckin by remember { mutableStateOf(value = true) }

    CompanySettingsDetailPage(
        modifier = modifier,
        title = "Notification Preferences",
        subtitle = "Configure job alerts, worker updates & summaries",
        icon = Icons.Outlined.Notifications,
        iconBgColor = Color(0xFFFDF2F8),
        iconTintColor = Color(0xFFDB2777),
        onBackClick = onBackClick,
    ) {
        DetailSectionHeader(title = "Push Notifications")
        DetailToggleItem(
            title = "Instant Job Request Alerts",
            subtitle = "Get notified immediately when a new customer request arrives",
            checked = pushAlerts,
            onCheckedChange = { pushAlerts = it },
        )
        DetailToggleItem(
            title = "Worker Check-in & Attendance",
            subtitle = "Alerts when assigned workers arrive at a job location",
            checked = workerCheckin,
            onCheckedChange = { workerCheckin = it },
        )

        Spacer(modifier = Modifier.height(16.dp))

        DetailSectionHeader(title = "Email & SMS Alerts")
        DetailToggleItem(
            title = "Daily Activity Email Summary",
            subtitle = "Receive end-of-day summary reports via email",
            checked = emailReports,
            onCheckedChange = { emailReports = it },
        )
        DetailToggleItem(
            title = "SMS Urgent Alerts",
            subtitle = "Send text messages for high-priority emergency requests",
            checked = smsAlerts,
            onCheckedChange = { smsAlerts = it },
        )
    }
}

@Composable
fun CompanyPrivacyDetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var isPublicProfile by remember { mutableStateOf(value = true) }
    var shareAnalytics by remember { mutableStateOf(value = false) }

    CompanySettingsDetailPage(
        modifier = modifier,
        title = "Privacy & Security",
        subtitle = "Control profile visibility, data sharing & login security",
        icon = Icons.Outlined.Lock,
        iconBgColor = Color(0xFFF3E8FF),
        iconTintColor = Color(0xFF9333EA),
        onBackClick = onBackClick,
    ) {
        DetailSectionHeader(title = "Profile Privacy")
        DetailToggleItem(
            title = "Public Company Profile",
            subtitle = "Allow potential clients to find and view your company profile",
            checked = isPublicProfile,
            onCheckedChange = { isPublicProfile = it },
        )
        DetailToggleItem(
            title = "Anonymous Performance Data",
            subtitle = "Share anonymized stats to improve platform matching",
            checked = shareAnalytics,
            onCheckedChange = { shareAnalytics = it },
        )

        Spacer(modifier = Modifier.height(16.dp))

        DetailSectionHeader(title = "Account Security")
        DetailSettingItem(title = "Change Password", value = "Last updated 30 days ago")
        DetailSettingItem(title = "Two-Factor Authentication", value = "Enabled (SMS + Authenticator)")
        DetailSettingItem(title = "Active Login Sessions", value = "2 Active Devices")
    }
}

@Composable
fun CompanyPreferencesDetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    CompanySettingsDetailPage(
        modifier = modifier,
        title = "App Preferences",
        subtitle = "Customize app language, theme & display settings",
        icon = Icons.Outlined.Tune,
        iconBgColor = Color(0xFFECFEFF),
        iconTintColor = Color(0xFF0891B2),
        onBackClick = onBackClick,
    ) {
        DetailSectionHeader(title = "Regional & Display")
        DetailSettingItem(title = "Language", value = "English (US)")
        DetailSettingItem(title = "Currency", value = "INR (₹)")
        DetailSettingItem(title = "Timezone", value = "IST (UTC+05:30)")

        Spacer(modifier = Modifier.height(16.dp))

        DetailSectionHeader(title = "Appearance")
        DetailSettingItem(title = "Theme", value = "System Default (Light)")
        DetailSettingItem(title = "Font Size", value = "Medium (Standard)")
    }
}

@Composable
private fun CompanySettingsDetailPage(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconTintColor: Color,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
    ) {
        // Back Header Button & Title
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                onClick = onBackClick,
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 2.dp,
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = Color(0xFF0F172A),
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .background(iconBgColor, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconTintColor,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A),
                    )
                }
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = Color(0xFF64748B),
                )
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shape = RoundedCornerShape(18.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9)),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
            ) {
                content()
            }
        }
    }
}

@Composable
private fun DetailSectionHeader(title: String) {
    Text(
        text = title.uppercase(),
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF059669),
        letterSpacing = 0.8.sp,
        modifier = Modifier.padding(bottom = 8.dp),
    )
}

@Composable
private fun DetailSettingItem(
    title: String,
    value: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1E293B),
            )
            Text(
                text = value,
                fontSize = 12.sp,
                color = Color(0xFF64748B),
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFF94A3B8),
            modifier = Modifier.size(18.dp),
        )
    }
    HorizontalDivider(color = Color(0xFFF8FAFC))
}

@Composable
private fun DetailToggleItem(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1E293B),
            )
            Text(
                text = subtitle,
                fontSize = 11.5.sp,
                color = Color(0xFF64748B),
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF059669),
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFFE2E8F0),
            ),
        )
    }
    HorizontalDivider(color = Color(0xFFF8FAFC))
}
