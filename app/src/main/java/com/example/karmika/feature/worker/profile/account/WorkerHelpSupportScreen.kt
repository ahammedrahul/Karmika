package com.example.karmika.feature.worker.profile.account

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocalPhone
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.karmika.feature.worker.profile.account.components.SupportCardItem
import com.example.karmika.feature.worker.profile.account.components.WorkerFaqCard
import com.example.karmika.feature.worker.profile.account.components.WorkerSupportTicketsCard

@Composable
fun WorkerHelpSupportScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onRaiseTicketClick: () -> Unit = {},
) {
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color(0xFF0F172A),
                    )
                }
                Text(
                    text = "Help & Support",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                )
            }
        },
        modifier = modifier,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Top Support Hub Header Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shadowElevation = 0.5.dp,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    // Badges Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF1F5F9),
                        ) {
                            Text(
                                text = "WORKER SUPPORT HUB",
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF475569),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFDCFCE7),
                        ) {
                            Text(
                                text = "24/7 Priority Desk Active",
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF059669),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            )
                        }
                    }

                    // Title & Subtitle
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Help, Safety & Support Center",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF0F172A),
                        )

                        Text(
                            text = "Get immediate assistance with payment inquiries, job disputes, police verification clearances, and 24/7 on-field emergency dispatch.",
                            fontSize = 11.5.sp,
                            color = Color(0xFF64748B),
                            lineHeight = 16.sp,
                        )
                    }

                    // Raise Support Ticket Button
                    Button(
                        onClick = onRaiseTicketClick,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF059669),
                            contentColor = Color.White,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                    ) {
                        Text(
                            text = "+ Raise Support Ticket",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }

            // Support Cards 2x2 Grid (2 Cards per Row)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Row 1: Helpline & WhatsApp
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SupportCardItem(
                        title = "Worker Helpline",
                        badgeText = "TOLL-FREE 24/7",
                        contactText = "1800-527-6452",
                        subtitle = "Toll-free phone support in Hindi, Punjabi, and English.",
                        buttonText = "Call Helpline Now ↗",
                        icon = Icons.Outlined.LocalPhone,
                        onClick = {},
                        modifier = Modifier.weight(1f),
                    )

                    SupportCardItem(
                        title = "WhatsApp Support",
                        badgeText = "INSTANT CHAT",
                        contactText = "+91 98765-43210",
                        subtitle = "Chat with Karmika automated assistant & live agents.",
                        buttonText = "Chat on WhatsApp ↗",
                        icon = Icons.Outlined.Chat,
                        onClick = {},
                        modifier = Modifier.weight(1f),
                    )
                }

                // Row 2: Email Grievance & Police Emergency Desk
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SupportCardItem(
                        title = "Email Grievance",
                        badgeText = "OFFICIAL DESK",
                        contactText = "support@karmika.gov.in",
                        subtitle = "Written formal support for documentation & audit appeals.",
                        buttonText = "Send Official Email ↗",
                        icon = Icons.Outlined.Email,
                        onClick = {},
                        modifier = Modifier.weight(1f),
                    )

                    SupportCardItem(
                        title = "Police Emergency Desk",
                        badgeText = "EMERGENCY SOS",
                        contactText = "112 / SOS Dispatch",
                        subtitle = "Immediate on-field safety or harassment incident hotline.",
                        buttonText = "Emergency Call 112 ↗",
                        icon = Icons.Outlined.Warning,
                        onClick = {},
                        isEmergency = true,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Frequently Asked Questions Card
            WorkerFaqCard()

            // My Support Tickets Card
            WorkerSupportTicketsCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview
@Composable
private fun WorkerHelpSupportScreenPreview() {
    WorkerHelpSupportScreen()
}
