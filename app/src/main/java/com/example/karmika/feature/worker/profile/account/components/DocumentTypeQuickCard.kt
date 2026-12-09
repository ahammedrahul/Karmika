package com.example.karmika.feature.worker.profile.account.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DocumentTypeQuickCard(
    title: String,
    description: String,
    badgeText: String,
    icon: ImageVector,
    actionText: String,
    onUploadClick: () -> Unit,
    modifier: Modifier = Modifier,
    isRecommended: Boolean = false,
    isUploaded: Boolean = false,
) {
    val badgeBg = when {
        isUploaded -> Color(0xFFDCFCE7)
        isRecommended -> Color(0xFFFEF3C7)
        else -> Color(0xFFFEE2E2)
    }
    val badgeTextTint = when {
        isUploaded -> Color(0xFF059669)
        isRecommended -> Color(0xFFD97706)
        else -> Color(0xFFDC2626)
    }
    val cardBorder = if (isUploaded) Color(0xFF86EFAC) else Color(0xFFE2E8F0)
    val displayBadgeText = if (isUploaded) "Uploaded" else badgeText
    val displayActionText = if (isUploaded) "Uploaded ✓" else actionText

    Surface(
        modifier = modifier.clickable(onClick = onUploadClick),
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        border = BorderStroke(1.dp, cardBorder),
        shadowElevation = 0.5.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            // Row 1: Icon Box (Left) & Badge Pill (Right)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .background(Color(0xFFF1F5F9), RoundedCornerShape(6.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color(0xFF0284C7),
                        modifier = Modifier.size(14.dp),
                    )
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = badgeBg,
                ) {
                    Text(
                        text = displayBadgeText,
                        fontSize = 8.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = badgeTextTint,
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                    )
                }
            }

            // Title
            Text(
                text = title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            // Description
            Text(
                text = description,
                fontSize = 9.5.sp,
                color = Color(0xFF64748B),
                lineHeight = 13.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.height(1.dp))

            // Action Link
            Text(
                text = displayActionText,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold,
                color = if (isUploaded) Color(0xFF059669) else Color(0xFF059669),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Preview
@Composable
private fun DocumentTypeQuickCardPreview() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        DocumentTypeQuickCard(
            title = "Aadhaar Card",
            description = "Government UIDAI Identity. Clear scan of front & back showing 12-digit number.",
            badgeText = "Required",
            icon = Icons.Outlined.Badge,
            actionText = "+ Upload Aadhaar",
            onUploadClick = {},
            isUploaded = true,
            modifier = Modifier.weight(1f),
        )

        DocumentTypeQuickCard(
            title = "PAN Card",
            description = "Income Tax Department card. Required for banking compliance & payouts.",
            badgeText = "Required",
            icon = Icons.Outlined.CreditCard,
            actionText = "+ Upload PAN Card",
            onUploadClick = {},
            isUploaded = false,
            modifier = Modifier.weight(1f),
        )
    }
}
