package com.example.karmika.feature.worker.profile.account.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String,
    val category: String,
)

@Composable
fun WorkerFaqCard(
    modifier: Modifier = Modifier,
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All Topics") }
    var expandedIndex by remember { mutableStateOf<Int?>(null) }

    val categories = listOf("All Topics", "Payments & UPI", "Verification & PVC", "Job Rules", "Safety")

    val faqList = listOf(
        FaqItem(
            id = "1",
            question = "How do daily payouts and UPI bank settlements work?",
            answer = "Daily earnings are automatically transferred to your registered UPI ID or bank account every morning by 8:00 AM after completing verified customer services.",
            category = "Payments & UPI",
        ),
        FaqItem(
            id = "2",
            question = "How long does Police & Aadhaar verification clearance take?",
            answer = "Aadhaar verification is processed instantly upon entering your UIDAI number and uploading your ID scan. Police clearance (PVC) background checks typically take 24–48 hours.",
            category = "Verification & PVC",
        ),
        FaqItem(
            id = "3",
            question = "What should I do if a customer cancels or is unresponsive upon arrival?",
            answer = "Wait at the location for 15 minutes, try calling through the in-app secure calling, and if unresponsive, tap 'Report Issue / Cancel' to receive compensation for your travel time.",
            category = "Job Rules",
        ),
        FaqItem(
            id = "4",
            question = "What is covered under the Karmika ₹5,00,000 On-Job Insurance?",
            answer = "Every active job booking includes accidental medical coverage up to ₹5,00,000 and daily hospital cash benefits during active service hours.",
            category = "Safety",
        ),
        FaqItem(
            id = "5",
            question = "Why am I not receiving new nearby job broadcast alerts?",
            answer = "Ensure your location permissions are set to 'Allow all the time', your profile status is set to 'Online', and your verification checklist steps are completed.",
            category = "Job Rules",
        ),
    )

    val filteredFaqs = faqList.filter { faq ->
        val matchesCategory = selectedCategory == "All Topics" || faq.category == selectedCategory
        val matchesSearch = searchQuery.isBlank() ||
            faq.question.contains(searchQuery, ignoreCase = true) ||
            faq.answer.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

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
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Header
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "Frequently Asked Questions",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF0F172A),
                )
                Text(
                    text = "Instant answers to common worker questions",
                    fontSize = 11.5.sp,
                    color = Color(0xFF64748B),
                )
            }

            HorizontalDivider(color = Color(0xFFF1F5F9))

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = "Search FAQs (e.g. payout, police, cancellation)...",
                        fontSize = 12.sp,
                        color = Color(0xFF94A3B8),
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Search",
                        tint = Color(0xFF64748B),
                        modifier = Modifier.size(18.dp),
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color(0xFF059669),
                    unfocusedBorderColor = Color(0xFFE2E8F0),
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp),
            )

            // Category Filter Pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                categories.forEach { cat ->
                    val isSelected = cat == selectedCategory
                    val bg = if (isSelected) Color(0xFF059669) else Color.White
                    val textTint = if (isSelected) Color.White else Color(0xFF64748B)
                    val border = if (isSelected) Color(0xFF059669) else Color(0xFFE2E8F0)

                    Surface(
                        onClick = { selectedCategory = cat },
                        shape = RoundedCornerShape(20.dp),
                        color = bg,
                        border = BorderStroke(1.dp, border),
                    ) {
                        Text(
                            text = cat,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = textTint,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        )
                    }
                }
            }

            // FAQ Accordion List
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                filteredFaqs.forEachIndexed { index, faq ->
                    val isExpanded = expandedIndex == index

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                expandedIndex = if (isExpanded) null else index
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF8FAFC),
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = faq.question,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0F172A),
                                    modifier = Modifier.weight(1f),
                                )

                                Icon(
                                    imageVector = if (isExpanded) Icons.Outlined.KeyboardArrowUp else Icons.Outlined.KeyboardArrowDown,
                                    contentDescription = null,
                                    tint = Color(0xFF64748B),
                                    modifier = Modifier.size(20.dp),
                                )
                            }

                            if (isExpanded) {
                                Text(
                                    text = faq.answer,
                                    fontSize = 11.5.sp,
                                    color = Color(0xFF475569),
                                    lineHeight = 16.sp,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun WorkerFaqCardPreview() {
    WorkerFaqCard(
        modifier = Modifier.padding(16.dp),
    )
}
