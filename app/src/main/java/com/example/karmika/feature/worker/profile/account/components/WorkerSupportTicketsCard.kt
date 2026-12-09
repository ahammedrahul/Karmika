package com.example.karmika.feature.worker.profile.account.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class SupportTicketItem(
    val id: String,
    val ticketId: String,
    val title: String,
    val description: String,
    val category: String,
    val createdDate: String,
    val status: String, // "Resolved", "In Progress"
    val helpdeskResponse: String? = null,
)

@Composable
fun WorkerSupportTicketsCard(
    modifier: Modifier = Modifier,
    onNewTicketClick: () -> Unit = {},
) {
    val tickets = listOf(
        SupportTicketItem(
            id = "1",
            ticketId = "TK-2024-8901",
            title = "UPI Settlement inquiry for Job #JOB-8821",
            description = "Job completed on 12 Sep, earnings settled via UPI reference UPI/4910284729.",
            category = "PAYMENTS",
            createdDate = "11/25/2026",
            status = "Resolved",
            helpdeskResponse = "Verified by Karmika Accounts: Payment of ₹1,400 successfully credited to ramesh.kumar@okhdfcbank on 12 Sep at 11:32 PM.",
        ),
        SupportTicketItem(
            id = "2",
            ticketId = "TK-2024-9142",
            title = "Police Clearance Certificate Re-upload Inspection",
            description = "Uploaded latest PVC certificate issued by Mohali Phase 8 Police Station.",
            category = "VERIFICATION",
            createdDate = "11/27/2026",
            status = "In Progress",
            helpdeskResponse = "Beat Verification Officer inquiry initiated with Mohali jurisdictional station. Clearance expected within 24 hours.",
        ),
    )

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
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Header Row: Title & New Ticket Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(1.dp),
                ) {
                    Text(
                        text = "My Support Tickets (${tickets.size})",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0F172A),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = "Track your submitted inquiries & resolutions",
                        fontSize = 10.5.sp,
                        color = Color(0xFF64748B),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                Button(
                    onClick = onNewTicketClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF059669),
                        contentColor = Color.White,
                    ),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    modifier = Modifier
                        .height(32.dp)
                        .padding(start = 6.dp),
                ) {
                    Text(
                        text = "+ New Ticket",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                    )
                }
            }

            HorizontalDivider(color = Color(0xFFF1F5F9))

            // Ticket Cards List
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                tickets.forEach { ticket ->
                    SupportTicketCardItem(ticket = ticket)
                }
            }
        }
    }
}

@Composable
private fun SupportTicketCardItem(
    ticket: SupportTicketItem,
) {
    val isResolved = ticket.status == "Resolved"
    val statusBg = if (isResolved) Color(0xFFDCFCE7) else Color(0xFFE0F2FE)
    val statusTint = if (isResolved) Color(0xFF059669) else Color(0xFF0369A1)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            // Top Row: Ticket ID + Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFF1F5F9),
                ) {
                    Text(
                        text = ticket.ticketId,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF475569),
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = statusBg,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Text(
                            text = ticket.status,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusTint,
                        )
                        if (!isResolved) {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null,
                                tint = statusTint,
                                modifier = Modifier.size(10.dp),
                            )
                        } else {
                            Text(
                                text = "✓",
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = statusTint,
                            )
                        }
                    }
                }
            }

            // Title & Description
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = ticket.title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = ticket.description,
                    fontSize = 10.5.sp,
                    color = Color(0xFF64748B),
                    lineHeight = 14.sp,
                )
            }

            // Helpdesk Response Box
            if (!ticket.helpdeskResponse.isNullOrBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFF0FDF4),
                    border = BorderStroke(1.dp, Color(0xFFDCFCE7)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Text(
                            text = "🏛️ Karmika Helpdesk Response:",
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF047857),
                        )
                        Text(
                            text = ticket.helpdeskResponse,
                            fontSize = 10.sp,
                            color = Color(0xFF1E293B),
                            lineHeight = 13.sp,
                        )
                    }
                }
            }

            // Bottom Row: Category & Created Date
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Category: ${ticket.category}",
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF64748B),
                )

                Text(
                    text = "Created: ${ticket.createdDate}",
                    fontSize = 9.5.sp,
                    color = Color(0xFF94A3B8),
                )
            }
        }
    }
}

@Preview
@Composable
private fun WorkerSupportTicketsCardPreview() {
    WorkerSupportTicketsCard(
        modifier = Modifier.padding(16.dp),
    )
}
