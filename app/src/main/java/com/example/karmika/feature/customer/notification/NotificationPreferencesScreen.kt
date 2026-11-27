package com.example.karmika.feature.customer.notification

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.karmika.core.ui.components.TopToast
import com.example.karmika.core.ui.designsystem.KarmikaColors

@Composable
fun NotificationPreferencesScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val screenBg = Color(0xFFF7FBF9)

    // SharedPreferences for persistent preference storage
    val prefs = remember { context.getSharedPreferences("notification_preferences", Context.MODE_PRIVATE) }

    var emailNotif by remember { mutableStateOf(prefs.getBoolean("email_notif", true)) }
    var smsNotif by remember { mutableStateOf(prefs.getBoolean("sms_notif", true)) }
    var bookingNotif by remember { mutableStateOf(prefs.getBoolean("booking_notif", true)) }
    var workerAlerts by remember { mutableStateOf(prefs.getBoolean("worker_alerts", true)) }
    var weeklyDigest by remember { mutableStateOf(prefs.getBoolean("weekly_digest", false)) }
    var inAppSounds by remember { mutableStateOf(prefs.getBoolean("in_app_sounds", true)) }
    var promotions by remember { mutableStateOf(prefs.getBoolean("promotions", false)) }

    var toastMessage by remember { mutableStateOf<String?>(null) }
    var isErrorToast by remember { mutableStateOf(false) }

    var pendingToggleAction by remember { mutableStateOf<(() -> Unit)?>(null) }
    var showRationaleDialog by remember { mutableStateOf(false) }

    fun handlePushNotificationToggle(
        prefKey: String,
        targetState: Boolean,
        onStateUpdate: (Boolean) -> Unit
    ) {
        if (targetState) {
            // Check runtime permission on Android 13+ (API 33)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val hasPermission = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED

                if (!hasPermission) {
                    pendingToggleAction = {
                        onStateUpdate(true)
                        prefs.edit().putBoolean(prefKey, true).apply()
                        toastMessage = "Notification preference enabled"
                        isErrorToast = false
                    }
                    showRationaleDialog = true
                    return
                }
            }
        }

        // Already has permission or turning OFF or API < 33
        onStateUpdate(targetState)
        prefs.edit().putBoolean(prefKey, targetState).apply()
        toastMessage = if (targetState) "Preference enabled" else "Preference disabled"
        isErrorToast = false
    }

    if (showRationaleDialog) {
        com.example.karmika.core.ui.components.NotificationPermissionRationaleDialog(
            onConfirm = {
                showRationaleDialog = false
                pendingToggleAction?.invoke()
                pendingToggleAction = null
            },
            onDismiss = {
                showRationaleDialog = false
                pendingToggleAction = null
            }
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        TopToast(
            message = toastMessage,
            isError = isErrorToast,
            onDismiss = { toastMessage = null }
        )

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(screenBg)
        ) {
            // =====================================================
            // HEADER
            // =====================================================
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
                    text = "Notification Preferences",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    color = Color(0xFF0F172A)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Color(0xFFE2E8F0))
            )

            // =====================================================
            // CONTENT AREA
            // =====================================================
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFEAF5EF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = null,
                            tint = Color(0xFF0D6338),
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Column {
                        Text(
                            text = "Notification Preferences",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F172A)
                        )
                        Text(
                            text = "Choose how and when you receive notifications.",
                            fontSize = 12.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Toggles List
                val items = listOf(
                    NotificationToggleItem(
                        icon = Icons.Outlined.Email,
                        iconTint = Color(0xFF3B82F6),
                        iconBg = Color(0xFFDBEAFE),
                        title = "Email Notifications",
                        subtitle = "Booking updates, receipts and offers",
                        checked = emailNotif,
                        onCheckedChange = { newState ->
                            handlePushNotificationToggle("email_notif", newState) { emailNotif = it }
                        }
                    ),
                    NotificationToggleItem(
                        icon = Icons.Outlined.ChatBubbleOutline,
                        iconTint = Color(0xFF8B5CF6),
                        iconBg = Color(0xFFF3E8FF),
                        title = "SMS Notifications",
                        subtitle = "Important alerts via text message",
                        checked = smsNotif,
                        onCheckedChange = { newState ->
                            handlePushNotificationToggle("sms_notif", newState) { smsNotif = it }
                        }
                    ),
                    NotificationToggleItem(
                        icon = Icons.Outlined.CalendarToday,
                        iconTint = Color(0xFF10B981),
                        iconBg = Color(0xFFD1FAE5),
                        title = "Booking Confirmations",
                        subtitle = "Push alerts for booking status changes",
                        checked = bookingNotif,
                        onCheckedChange = { newState ->
                            handlePushNotificationToggle("booking_notif", newState) { bookingNotif = it }
                        }
                    ),
                    NotificationToggleItem(
                        icon = Icons.Outlined.Alarm,
                        iconTint = Color(0xFFF59E0B),
                        iconBg = Color(0xFFFEF3C7),
                        title = "Worker Arrival Alerts",
                        subtitle = "Know when your professional is nearby",
                        checked = workerAlerts,
                        onCheckedChange = { newState ->
                            handlePushNotificationToggle("worker_alerts", newState) { workerAlerts = it }
                        }
                    ),
                    NotificationToggleItem(
                        icon = Icons.Outlined.Assessment,
                        iconTint = Color(0xFF6366F1),
                        iconBg = Color(0xFFE0E7FF),
                        title = "Weekly Digest",
                        subtitle = "Summary of your bookings and activity",
                        checked = weeklyDigest,
                        onCheckedChange = { newState ->
                            handlePushNotificationToggle("weekly_digest", newState) { weeklyDigest = it }
                        }
                    ),
                    NotificationToggleItem(
                        icon = Icons.Outlined.NotificationsActive,
                        iconTint = Color(0xFFEF4444),
                        iconBg = Color(0xFFFEE2E2),
                        title = "In-App Sounds",
                        subtitle = "Sound effects for messages and alerts",
                        checked = inAppSounds,
                        onCheckedChange = { newState ->
                            handlePushNotificationToggle("in_app_sounds", newState) { inAppSounds = it }
                        }
                    ),
                    NotificationToggleItem(
                        icon = Icons.Outlined.LocalOffer,
                        iconTint = Color(0xFFEC4899),
                        iconBg = Color(0xFFFCE7F3),
                        title = "Promotions & Offers",
                        subtitle = "Special deals and new service announcements",
                        checked = promotions,
                        onCheckedChange = { newState ->
                            handlePushNotificationToggle("promotions", newState) { promotions = it }
                        }
                    )
                )

                items.forEachIndexed { index, item ->
                    NotificationToggleRow(item = item)

                    if (index < items.size - 1) {
                        HorizontalDivider(
                            color = Color(0xFFF1F5F9),
                            thickness = 1.dp
                        )
                    }
                }
            }
        }
    }
}

data class NotificationToggleItem(
    val icon: ImageVector,
    val iconTint: Color,
    val iconBg: Color,
    val title: String,
    val subtitle: String,
    val checked: Boolean,
    val onCheckedChange: (Boolean) -> Unit
)

@Composable
private fun NotificationToggleRow(item: NotificationToggleItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(item.iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = item.iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = item.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )

                Text(
                    text = item.subtitle,
                    fontSize = 11.sp,
                    color = Color(0xFF64748B),
                    lineHeight = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Switch(
            checked = item.checked,
            onCheckedChange = item.onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = KarmikaColors.Primary,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFFCBD5E1),
                uncheckedBorderColor = Color.Transparent
            )
        )
    }
}
