package com.example.karmika.feature.customer.profile

import androidx.compose.foundation.BorderStroke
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
fun PrivacyPolicyScreen(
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
                        text = "Privacy Policy",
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
                        text = "Privacy Policy — Karmika",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        ),
                        color = primaryGreen
                    )
                    Text(
                        text = "Effective Date: November 22, 2026\nApp Name: Karmika (Verified Urban Service Cooperative Network)",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                        color = subtitleText
                    )

                    HorizontalDivider(color = lightBorder)

                    PolicySection(
                        title = "1. Introduction",
                        content = "Welcome to Karmika. Karmika is an urban service cooperative platform connecting customers with verified professional service providers, technicians, and cooperative networks for home repair, maintenance, cleaning, electrical, plumbing, and other on-demand services.\n\nWe are committed to protecting your personal information and your right to privacy. This Privacy Policy explains how we collect, use, disclose, and safeguard your information when you use our mobile application and related services."
                    )

                    PolicySection(
                        title = "2. Information We Collect",
                        content = "• Account & Profile Information: Full name, email address, phone number, profile picture, and role collected during sign-up and onboarding.\n• Location & Service Address: Street address, city, state, and PIN code provided during booking or profile setup to facilitate on-site service delivery.\n• Payment & Financial Information: Transaction IDs, payment mode (UPI, Credit/Debit Card, Net Banking, Wallet), and payment timestamps processed securely through escrow-protected payment gateways.\n• Booking & Service Records: Service requests, booking history, scheduled time slots, invoices, tax details (GSTIN/SAC), and job completion verifications."
                    )

                    PolicySection(
                        title = "3. How We Use Your Information",
                        content = "• Service Fulfillment: To match customers with qualified cooperative service providers and facilitate home service scheduling and delivery.\n• Secure Escrow Payments: To process transactions, hold funds in escrow until both parties confirm job completion, and generate GST-compliant digital tax invoices.\n• Communication & Verification: To send booking confirmations, OTP verifications, payment receipts, status updates, and customer support responses.\n• Platform Safety & Compliance: To verify worker credentials, maintain cooperative service standards, prevent fraud, and ensure dispute resolution."
                    )

                    PolicySection(
                        title = "4. Information Sharing & Disclosure",
                        content = "• With Service Providers / Workers: We share the customer's name, phone number, and service address with the assigned service provider/worker solely to fulfill the requested booking.\n• Legal & Cooperative Compliance: We may disclose information if required by law, court order, or cooperative platform regulations.\n• Service & Payment Partners: Trusted third-party payment gateways and cloud infrastructure providers assisting in secure transaction processing."
                    )

                    PolicySection(
                        title = "5. Data Security & Escrow Protection",
                        content = "We implement robust technical and organizational security measures, including data encryption in transit and at rest, secure authentication, and escrow security where funds are held securely until verified job completion by both parties."
                    )

                    PolicySection(
                        title = "6. Your Rights & Contact Us",
                        content = "You can view and update your profile details at any time within the app under Profile and Account Settings. If you have questions or concerns regarding this Privacy Policy, please contact our 24/7 support team at support@karmika.in or call 1800-KARMIKA."
                    )
                }
            }
        }
    }
}

@Composable
private fun PolicySection(title: String, content: String) {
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
