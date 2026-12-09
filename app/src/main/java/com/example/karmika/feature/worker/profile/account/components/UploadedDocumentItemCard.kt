package com.example.karmika.feature.worker.profile.account.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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

data class SubmittedDocument(
    val id: String = System.currentTimeMillis().toString(),
    val title: String,
    val documentNumber: String,
    val fileUri: String?,
    val status: String = "Under Review",
    val uploadDate: String = "11/28/2026",
    val isMandatory: Boolean = true,
)

@Composable
fun UploadedDocumentItemCard(
    document: SubmittedDocument,
    onPreviewClick: (String?) -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val statusBg = when (document.status) {
        "Verified" -> Color(0xFFDCFCE7)
        "Action Required" -> Color(0xFFFEE2E2)
        else -> Color(0xFFE0F2FE)
    }
    val statusTint = when (document.status) {
        "Verified" -> Color(0xFF059669)
        "Action Required" -> Color(0xFFDC2626)
        else -> Color(0xFF0369A1)
    }

    val icon: ImageVector = when {
        document.title.contains("Aadhaar", ignoreCase = true) -> Icons.Outlined.Badge
        document.title.contains("PAN", ignoreCase = true) -> Icons.Outlined.CreditCard
        document.title.contains("Location", ignoreCase = true) || document.title.contains("Address", ignoreCase = true) -> Icons.Outlined.LocationOn
        else -> Icons.Outlined.Shield
    }

    val maskedNumber = if (document.documentNumber.length >= 4) {
        "•••• •••• " + document.documentNumber.takeLast(4)
    } else if (document.documentNumber.isNotBlank()) {
        "•••• •••• " + document.documentNumber
    } else {
        "•••• •••• 1324"
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        shadowElevation = 0.5.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Top Row: Uploaded Badge (left) & Under Review Badge (right)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFDCFCE7),
                ) {
                    Text(
                        text = "Uploaded",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF059669),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = statusBg,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Text(
                            text = document.status,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusTint,
                        )
                        if (document.status == "Under Review") {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null,
                                tint = statusTint,
                                modifier = Modifier.size(12.dp),
                            )
                        }
                    }
                }
            }

            // Middle Section: Icon Box + Title & Masked Number
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color(0xFFF8FAFC), RoundedCornerShape(8.dp))
                        .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color(0xFF0284C7),
                        modifier = Modifier.size(20.dp),
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                    Text(
                        text = document.title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A),
                    )

                    Text(
                        text = maskedNumber,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF64748B),
                    )
                }
            }

            HorizontalDivider(color = Color(0xFFF1F5F9))

            // Bottom Section: File Name + Upload Date & Preview/Delete Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                    Text(
                        text = "Document_Scan_${document.title.take(4)}.pdf",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF334155),
                    )
                    Text(
                        text = "Uploaded ${document.uploadDate}",
                        fontSize = 10.sp,
                        color = Color(0xFF94A3B8),
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // Preview Button
                    Surface(
                        onClick = { onPreviewClick(document.fileUri) },
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFDCFCE7),
                        border = BorderStroke(1.dp, Color(0xFF86EFAC)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = "Preview",
                                tint = Color(0xFF059669),
                                modifier = Modifier.size(13.dp),
                            )
                            Text(
                                text = "Preview",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF059669),
                            )
                        }
                    }

                    // Delete Button
                    Surface(
                        onClick = onDeleteClick,
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFFEE2E2),
                        border = BorderStroke(1.dp, Color(0xFFFCA5A5)),
                    ) {
                        IconButton(
                            onClick = onDeleteClick,
                            modifier = Modifier.size(28.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.DeleteOutline,
                                contentDescription = "Delete",
                                tint = Color(0xFFDC2626),
                                modifier = Modifier.size(15.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}
