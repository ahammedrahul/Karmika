package com.example.karmika.feature.company.profile.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
fun CompanyGeneralCard(
    modifier: Modifier = Modifier,
    onBusinessDetailsClick: () -> Unit = {},
    onOperatingHoursClick: () -> Unit = {},
    onContactInfoClick: () -> Unit = {},
) {
    CompanySettingsCard(
        modifier = modifier,
        icon = Icons.Outlined.Info,
        iconBgColor = Color(0xFFEFF6FF),
        iconTintColor = Color(0xFF2563EB),
        title = "General",
        subtitle = "Basic information, working hours & contact details",
    ) {
        CompanySettingsRow(
            title = "Business Information",
            subtitle = "Registration number, category & legal name",
            onClick = onBusinessDetailsClick,
        )
        HorizontalDivider(color = Color(0xFFF1F5F9))
        CompanySettingsRow(
            title = "Operating Hours",
            subtitle = "Mon - Sat (8:00 AM - 7:00 PM)",
            onClick = onOperatingHoursClick,
        )
        HorizontalDivider(color = Color(0xFFF1F5F9))
        CompanySettingsRow(
            title = "Contact Details",
            subtitle = "Email, phone number & business address",
            onClick = onContactInfoClick,
        )
    }
}

@Composable
fun CompanyNotificationsCard(
    modifier: Modifier = Modifier,
    onNotificationSettingsClick: () -> Unit = {},
) {
    var pushEnabled by remember { mutableStateOf(value = true) }
    var emailEnabled by remember { mutableStateOf(value = true) }

    CompanySettingsCard(
        modifier = modifier,
        icon = Icons.Outlined.Notifications,
        iconBgColor = Color(0xFFFDF2F8),
        iconTintColor = Color(0xFFDB2777),
        title = "Notifications",
        subtitle = "Manage job request alerts, worker updates & summaries",
    ) {
        CompanySettingsToggleRow(
            title = "Job Request Alerts",
            subtitle = "Instant push notification when new work is posted",
            checked = pushEnabled,
            onCheckedChange = { pushEnabled = it },
        )
        HorizontalDivider(color = Color(0xFFF1F5F9))
        CompanySettingsToggleRow(
            title = "Daily Activity Summary",
            subtitle = "Receive email summaries of daily worker activity",
            checked = emailEnabled,
            onCheckedChange = { emailEnabled = it },
        )
        HorizontalDivider(color = Color(0xFFF1F5F9))
        CompanySettingsRow(
            title = "Advanced Notification Rules",
            subtitle = "Customize alerts by service category",
            onClick = onNotificationSettingsClick,
        )
    }
}

@Composable
fun CompanyPrivacyCard(
    modifier: Modifier = Modifier,
    onSecuritySettingsClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
) {
    CompanySettingsCard(
        modifier = modifier,
        icon = Icons.Outlined.Lock,
        iconBgColor = Color(0xFFF3E8FF),
        iconTintColor = Color(0xFF9333EA),
        title = "Privacy",
        subtitle = "Control profile visibility, data sharing & security",
    ) {
        CompanySettingsRow(
            title = "Profile Visibility",
            subtitle = "Public to all clients & registered workers",
            onClick = onSecuritySettingsClick,
        )
        HorizontalDivider(color = Color(0xFFF1F5F9))
        CompanySettingsRow(
            title = "Security & Login",
            subtitle = "Password, two-factor auth & session logs",
            onClick = onSecuritySettingsClick,
        )
        HorizontalDivider(color = Color(0xFFF1F5F9))
        CompanySettingsRow(
            title = "Privacy Policy & Data Usage",
            subtitle = "Read data protection policy and terms",
            onClick = onPrivacyPolicyClick,
        )
    }
}

@Composable
fun CompanyPreferencesCard(
    modifier: Modifier = Modifier,
    onLanguageClick: () -> Unit = {},
    onThemeClick: () -> Unit = {},
) {
    CompanySettingsCard(
        modifier = modifier,
        icon = Icons.Outlined.Tune,
        iconBgColor = Color(0xFFECFEFF),
        iconTintColor = Color(0xFF0891B2),
        title = "Preference",
        subtitle = "Customize app language, theme & regional options",
    ) {
        CompanySettingsRow(
            title = "Language & Regional Format",
            subtitle = "English (US) · INR (₹)",
            onClick = onLanguageClick,
        )
        HorizontalDivider(color = Color(0xFFF1F5F9))
        CompanySettingsRow(
            title = "App Theme",
            subtitle = "Light theme (System default)",
            onClick = onThemeClick,
        )
    }
}

@Composable
private fun CompanySettingsCard(
    icon: ImageVector,
    iconBgColor: Color,
    iconTintColor: Color,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color.White,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 0.dp,
        border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .background(iconBgColor, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTintColor,
                        modifier = Modifier.size(20.dp),
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A),
                    )
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = Color(0xFF64748B),
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
            ) {
                content()
            }
        }
    }
}

@Composable
private fun CompanySettingsRow(
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(
            modifier = Modifier.weight(1f),
        ) {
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
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFF94A3B8),
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
private fun CompanySettingsToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(
            modifier = Modifier.weight(1f),
        ) {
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
}
