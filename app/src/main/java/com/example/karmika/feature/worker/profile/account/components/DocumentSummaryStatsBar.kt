package com.example.karmika.feature.worker.profile.account.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DocumentSummaryStatsBar(
    modifier: Modifier = Modifier,
    totalDocuments: Int = 0,
    verifiedCount: Int = 0,
    underVerificationCount: Int = 0,
    actionRequiredCount: Int = 0,
) {
    val dividerColor = Color(0xFFCBD5E1)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        shadowElevation = 0.5.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Top Row: Total Documents | Verified & Approved
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                StatItem(
                    label = "TOTAL DOCUMENTS",
                    value = totalDocuments.toString(),
                    valueColor = Color(0xFF0F172A),
                    modifier = Modifier.weight(1f),
                )

                VerticalDivider(
                    color = dividerColor,
                    thickness = 1.dp,
                    modifier = Modifier.padding(vertical = 2.dp),
                )

                StatItem(
                    label = "VERIFIED & APPROVED",
                    value = verifiedCount.toString(),
                    valueColor = Color(0xFF059669),
                    modifier = Modifier.weight(1f),
                )
            }

            // Horizontal Partition Line
            HorizontalDivider(
                color = dividerColor,
                thickness = 1.dp,
                modifier = Modifier.fillMaxWidth(),
            )

            // Bottom Row: Under Verification | Action Required
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                StatItem(
                    label = "UNDER VERIFICATION",
                    value = underVerificationCount.toString(),
                    valueColor = Color(0xFFD97706),
                    modifier = Modifier.weight(1f),
                )

                VerticalDivider(
                    color = dividerColor,
                    thickness = 1.dp,
                    modifier = Modifier.padding(vertical = 2.dp),
                )

                StatItem(
                    label = "ACTION REQUIRED",
                    value = actionRequiredCount.toString(),
                    valueColor = Color(0xFFDC2626),
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun StatItem(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = label,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF64748B),
        )
        Text(
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = valueColor,
        )
    }
}

@Preview
@Composable
private fun DocumentSummaryStatsBarPreview() {
    DocumentSummaryStatsBar(
        totalDocuments = 0,
        verifiedCount = 0,
        underVerificationCount = 0,
        actionRequiredCount = 0,
    )
}
