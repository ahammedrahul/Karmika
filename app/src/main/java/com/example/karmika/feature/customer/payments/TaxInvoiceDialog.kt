package com.example.karmika.feature.customer.payments

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Print
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.karmika.core.data.session.CurrentUserData

@Composable
fun TaxInvoiceDialog(
    payment: PaymentItemUiModel,
    currentUser: CurrentUserData,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val webView = remember {
        WebView(context).apply {
            settings.javaScriptEnabled = true
        }
    }

    val customerName = currentUser.fullName.ifBlank { "Rahul Ahammed" }
    val customerEmail = currentUser.email.ifBlank { "ahammedrahul791@gmail.com" }
    val customerPhone = currentUser.phone.ifBlank { "916909972557" }
    val customerCity = currentUser.city.ifBlank { "Chandigarh" }
    val customerState = currentUser.state.ifBlank { "Punjab" }
    val customerLocation = if (customerCity.isNotBlank() && customerState.isNotBlank()) "$customerCity, $customerState" else "Chandigarh, Punjab"

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Top Action Bar (Improved: Non-overlapping rows)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color(0xFFE8F7EE),
                            border = BorderStroke(0.5.dp, Color(0xFFD9EDE2))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF047D37))
                                )
                                Text(
                                    text = "GST Compliant Digital Tax Invoice",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    ),
                                    color = Color(0xFF047D37)
                                )
                            }
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFF1F5F9))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color(0xFF10251D),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = {
                            val baseFare = (payment.amount * 0.85).toInt()
                            val safetyFee = payment.amount - baseFare
                            val htmlContent = """
                                <html>
                                <head>
                                    <style>
                                        body { font-family: Helvetica, Arial, sans-serif; padding: 20px; color: #10251D; }
                                        h1 { color: #047D37; font-size: 24px; margin-bottom: 4px; }
                                        .header { display: flex; justify-content: space-between; border-bottom: 2px solid #047D37; padding-bottom: 15px; margin-bottom: 20px; }
                                        .section { margin-bottom: 15px; }
                                        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
                                        th, td { border: 1px solid #CBD5E1; padding: 8px 12px; text-align: left; font-size: 13px; }
                                        th { background-color: #F1F5F9; color: #475569; }
                                        .totals { float: right; width: 300px; margin-top: 15px; }
                                        .totals td { border: none; padding: 4px 0; }
                                    </style>
                                </head>
                                <body>
                                    <div class="header">
                                        <div>
                                            <h1>KARMIKA</h1>
                                            <p style="color: #64748B; font-size: 12px;">Verified Urban Service Cooperative Network</p>
                                        </div>
                                        <div style="text-align: right;">
                                            <h2 style="margin: 0; color: #10251D;">TAX INVOICE</h2>
                                            <p style="margin: 2px 0; color: #64748B; font-size: 13px;">#INV-${payment.bookingId}</p>
                                            <p style="margin: 2px 0; color: #047D37; font-size: 12px; font-weight: bold;">• ${payment.status.uppercase()}</p>
                                        </div>
                                    </div>
                                    <div class="section">
                                        <p><strong>Invoice Date:</strong> ${payment.date} | <strong>Booking Ref:</strong> ${payment.bookingId}</p>
                                        <p><strong>Transaction ID:</strong> ${payment.transactionId} | <strong>Payment Mode:</strong> ${payment.paymentMode}</p>
                                    </div>
                                    <div class="section">
                                        <div style="border: 1px solid #CBD5E1; padding: 10px; border-radius: 8px; margin-bottom: 10px;">
                                            <p style="margin: 0 0 5px 0; font-size: 11px; color: #64748B; font-weight: bold;">BILLED TO (CUSTOMER)</p>
                                            <p style="margin: 2px 0; font-weight: bold;">$customerName</p>
                                            <p style="margin: 2px 0; color: #64748B; font-size: 12px;">$customerEmail</p>
                                            <p style="margin: 2px 0; color: #64748B; font-size: 12px;">$customerPhone</p>
                                            <p style="margin: 2px 0; font-size: 12px;">Location: $customerLocation</p>
                                        </div>
                                        <div style="border: 1px solid #CBD5E1; padding: 10px; border-radius: 8px;">
                                            <p style="margin: 0 0 5px 0; font-size: 11px; color: #64748B; font-weight: bold;">SERVICE PROVIDER</p>
                                            <p style="margin: 2px 0; font-weight: bold;">${payment.providerName}</p>
                                            <p style="margin: 2px 0; color: #64748B; font-size: 12px;">Karmika Urban Cooperative Platform</p>
                                            <p style="margin: 2px 0; font-size: 12px;">GSTIN: ${payment.gstin} | SAC: ${payment.sac}</p>
                                        </div>
                                    </div>
                                    <table>
                                        <tr>
                                            <th>Service Description</th>
                                            <th>Scheduled Slot</th>
                                            <th>Base Fare</th>
                                            <th>Total</th>
                                        </tr>
                                        <tr>
                                            <td><strong>${payment.serviceName}</strong><br><span style="color: #64748B; font-size: 11px;">Professional inspection & workmanship</span></td>
                                            <td>${payment.scheduledDate}<br>${payment.scheduledTime}</td>
                                            <td>₹$baseFare</td>
                                            <td>₹$baseFare</td>
                                        </tr>
                                        <tr>
                                            <td><strong>Karmika Safety & Escrow</strong><br><span style="color: #64748B; font-size: 11px;">100% money-back guarantee & insurance</span></td>
                                            <td>Standard</td>
                                            <td>₹$safetyFee</td>
                                            <td>₹$safetyFee</td>
                                        </tr>
                                    </table>
                                    <div style="margin-top: 20px; overflow: hidden;">
                                        <div class="totals">
                                            <table>
                                                <tr><td>Subtotal:</td><td style="text-align: right;">₹${payment.amount - 46}</td></tr>
                                                <tr><td>Taxes (18% GST):</td><td style="text-align: right;">₹46</td></tr>
                                                <tr style="font-weight: bold; font-size: 15px; color: #047D37;"><td>Total Paid:</td><td style="text-align: right;">₹${payment.amount}</td></tr>
                                            </table>
                                        </div>
                                    </div>
                                </body>
                                </html>
                            """.trimIndent()

                            webView.loadDataWithBaseURL(null, htmlContent, "text/html", "UTF-8", null)
                            val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
                            printManager?.print(
                                "Invoice_${payment.bookingId}",
                                webView.createPrintDocumentAdapter("Invoice_${payment.bookingId}"),
                                PrintAttributes.Builder().build()
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Print,
                            contentDescription = "Print",
                            modifier = Modifier.size(16.dp),
                            tint = Color(0xFF10251D)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Print / Save PDF",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, fontSize = 12.sp),
                            color = Color(0xFF10251D)
                        )
                    }
                }

                HorizontalDivider(color = Color(0xFFE2E8F0))

                // Header: KARMIKA & TAX INVOICE (Stacked Vertically for spacious layout)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                            Text(
                                text = "KARMIKA",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    letterSpacing = 1.sp
                                ),
                                color = Color(0xFF047D37)
                            )
                            Text(
                                text = "Verified Urban Service Cooperative Network",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = Color(0xFF64748B)
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (payment.status.equals("Successful", true)) Color(0xFFE8F7EE) else Color(0xFFFEF3C7)
                        ) {
                            Text(
                                text = "• ${payment.status.uppercase()}",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.5.sp
                                ),
                                color = if (payment.status.equals("Successful", true)) Color(0xFF047D37) else Color(0xFFD97706)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "TAX INVOICE",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                letterSpacing = 0.5.sp
                            ),
                            color = Color(0xFF10251D)
                        )
                        Text(
                            text = "#INV-${payment.bookingId}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold, fontSize = 11.5.sp),
                            color = Color(0xFF64748B)
                        )
                    }
                }

                // Meta Bar: Invoice Date, Booking Ref, Transaction ID, Payment Mode in 2x2 Grid
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(0.5.dp, Color(0xFFE2E8F0))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "INVOICE DATE", fontSize = 9.5.sp, fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                                Text(text = payment.date, fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "BOOKING REFERENCE", fontSize = 9.5.sp, fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                                Text(text = payment.bookingId, fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D))
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "TRANSACTION ID", fontSize = 9.5.sp, fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                                Text(text = payment.transactionId, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "PAYMENT MODE", fontSize = 9.5.sp, fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                                Text(text = payment.paymentMode, fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D))
                            }
                        }
                    }
                }

                // Billed To & Service Provider Cards (Aligned Vertically)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Billed To (Customer)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(10.dp)),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "BILLED TO (CUSTOMER)",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 9.5.sp),
                                color = Color(0xFF64748B)
                            )
                            Text(
                                text = customerName,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, fontSize = 13.sp),
                                color = Color(0xFF10251D)
                            )
                            Text(
                                text = customerEmail,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = Color(0xFF64748B)
                            )
                            Text(
                                text = customerPhone,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = Color(0xFF64748B)
                            )
                            Text(
                                text = "Location: $customerLocation",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium, fontSize = 11.sp),
                                color = Color(0xFF10251D)
                            )
                        }
                    }

                    // Service Provider (Company)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(10.dp)),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "SERVICE PROVIDER",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 9.5.sp),
                                    color = Color(0xFF64748B)
                                )
                                Text(
                                    text = "✓ Verified",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 9.5.sp),
                                    color = Color(0xFF047D37)
                                )
                            }
                            Text(
                                text = payment.providerName,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, fontSize = 13.sp),
                                color = Color(0xFF10251D)
                            )
                            Text(
                                text = "Karmika Urban Cooperative Platform",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.5.sp),
                                color = Color(0xFF64748B)
                            )
                            Text(
                                text = "GSTIN: ${payment.gstin} • SAC: ${payment.sac}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium, fontSize = 11.sp),
                                color = Color(0xFF10251D)
                            )
                        }
                    }
                }

                // Service Items Table Header
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFF1F5F9),
                    border = BorderStroke(0.5.dp, Color(0xFFCBD5E1))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "SERVICE DESCRIPTION", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF475569), modifier = Modifier.weight(1.8f))
                        Text(text = "SLOT", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF475569), modifier = Modifier.weight(1.0f))
                        Text(text = "FARE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF475569), modifier = Modifier.weight(0.6f))
                        Text(text = "TOTAL", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF475569), modifier = Modifier.weight(0.6f))
                    }
                }

                val baseFare = (payment.amount * 0.85).toInt()
                val safetyFee = payment.amount - baseFare

                // Item 1: Main Service
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1.8f)) {
                        Text(text = payment.serviceName, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF10251D), maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(text = "Professional inspection & workmanship", fontSize = 10.sp, color = Color(0xFF64748B), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    Column(modifier = Modifier.weight(1.0f)) {
                        Text(text = payment.scheduledDate, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color(0xFF10251D))
                        Text(text = payment.scheduledTime, fontSize = 10.sp, color = Color(0xFF64748B))
                    }
                    Text(text = "₹$baseFare", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D), modifier = Modifier.weight(0.6f))
                    Text(text = "₹$baseFare", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF10251D), modifier = Modifier.weight(0.6f))
                }

                HorizontalDivider(color = Color(0xFFE2E8F0))

                // Item 2: Safety & Escrow Protection
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1.8f)) {
                        Text(text = "Karmika Safety & Escrow", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF10251D))
                        Text(text = "100% money-back guarantee & insurance", fontSize = 10.sp, color = Color(0xFF64748B), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    Text(text = "Standard", fontSize = 11.sp, color = Color(0xFF64748B), modifier = Modifier.weight(1.0f))
                    Text(text = "₹$safetyFee", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D), modifier = Modifier.weight(0.6f))
                    Text(text = "₹$safetyFee", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF10251D), modifier = Modifier.weight(0.6f))
                }

                HorizontalDivider(color = Color(0xFFE2E8F0))

                // Bottom section: Escrow notice & Totals
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Escrow Notice Box
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .border(0.5.dp, Color(0xFFD9EDE2), RoundedCornerShape(10.dp)),
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFFE8F7EE)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFF047D37),
                                modifier = Modifier.size(18.dp)
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                                Text(
                                    text = "Escrow Protected",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, fontSize = 11.sp),
                                    color = Color(0xFF047D37)
                                )
                                Text(
                                    text = "Funds held securely until completion.",
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
                                    color = Color(0xFF64748B)
                                )
                            }
                        }
                    }

                    // Totals Card
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .border(0.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(10.dp)),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(text = "Subtotal:", fontSize = 11.sp, color = Color(0xFF64748B))
                                Text(text = "₹${payment.amount - 46}", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D))
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(text = "Taxes (18% GST):", fontSize = 11.sp, color = Color(0xFF64748B))
                                Text(text = "₹46", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10251D))
                            }
                            HorizontalDivider(color = Color(0xFFE2E8F0))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(text = "Total Paid:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF10251D))
                                Text(text = "₹${payment.amount}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF047D37))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Footer legal text
                Text(
                    text = "Computer-generated tax invoice issued under cooperative platform rules. No signature required.\nSupport: support@karmika.in | 1800-KARMIKA",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.5.sp),
                    color = Color(0xFF64748B),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
