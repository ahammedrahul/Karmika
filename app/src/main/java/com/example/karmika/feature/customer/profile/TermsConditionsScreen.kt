package com.example.karmika.feature.customer.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TermsConditionsScreen(
    onBackClick: () -> Unit = {}
) {
    val primaryGreen = Color(0xFF047D37)
    val darkText = Color(0xFF10251D)
    val subtitleText = Color(0xFF64748B)
    val lightBorder = Color(0xFFD9EDE2)

    Scaffold(
        containerColor = Color(0xFFF7FCF9),
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(1.dp, lightBorder, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = darkText,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "Terms & Conditions",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        color = darkText
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, lightBorder, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Terms of Service & User Agreement",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        ),
                        color = primaryGreen
                    )
                    Text(
                        text = "Effective Date: November 22, 2026\nPlatform: Karmika (Verified Urban Service Cooperative Network)",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                        color = subtitleText
                    )

                    HorizontalDivider(color = lightBorder)

                    TermsSection(
                        title = "1. Acceptance of Terms",
                        content = "By accessing or using the Karmika mobile application and services, you agree to be bound by these Terms and Conditions. If you do not agree to all terms, please do not use our platform."
                    )

                    TermsSection(
                        title = "2. User Accounts & Registration",
                        content = "• You must provide accurate, current, and complete information during registration and onboarding.\n• You are responsible for maintaining the confidentiality of your account credentials and for all activities under your account."
                    )

                    TermsSection(
                        title = "3. Booking & Service Delivery",
                        content = "• Karmika acts as a cooperative platform connecting customers with verified professional service providers.\n• Service schedules, pricing, and scope are agreed upon during booking. Providers maintain professional standards and guaranteed workmanship."
                    )

                    TermsSection(
                        title = "4. Secure Escrow Payments",
                        content = "• All payments made through Karmika are protected by our secure escrow system.\n• Funds are held securely in escrow and are released to service providers only after both the customer and the provider verify successful job completion."
                    )

                    TermsSection(
                        title = "5. Cancellations & Refunds",
                        content = "• Bookings can be cancelled prior to worker dispatch in accordance with our cancellation policy.\n• Eligible refunds for cancelled or disputed services are automatically processed back to the original payment method."
                    )

                    TermsSection(
                        title = "6. Limitation of Liability & Support",
                        content = "• Karmika facilitates service coordination between customers and cooperative providers.\n• For support, billing inquiries, or disputes, contact our 24/7 support team at support@karmika.in or call 1800-KARMIKA."
                    )
                }
            }
        }
    }
}

@Composable
private fun TermsSection(title: String, content: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp
            ),
            color = Color(0xFF10251D)
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 12.sp,
                lineHeight = 18.sp
            ),
            color = Color(0xFF64748B)
        )
    }
}
