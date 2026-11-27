package com.example.karmika.feature.customer.booking_confirmation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Wallet
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.karmika.domain.customer.model.Booking
import com.example.karmika.feature.customer.booking.CustomerBookingViewModel
import com.example.karmika.feature.customer.payments.CustomerPaymentsViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.karmika.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val PrimaryGreen = Color(0xFF047D37)
private val LightGreenSurface = Color(0xFFE8F7EE)
private val LightGreenBorder = Color(0xFFD9EDE2)
private val DarkText = Color(0xFF10251D)
private val SubtitleText = Color(0xFF64748B)
private val BorderColor = Color(0xFFCBD5E1)

@Composable
fun BookingConfirmationScreen(
    bookingId: String = "REQ-1001",
    serviceName: String = "Residential Electrical Repair & Wiring",
    companyName: String = "Apex Cooperative Services Ltd",
    bookingDate: String = "21 Nov 2026",
    bookingTime: String = "10:00 AM",
    address: String = "123 Main Street, Bengaluru",
    employeeCount: Int = 1,
    totalAmount: Int = 299,
    status: String = "PENDING",
    onViewBookingsClick: () -> Unit = {},
    onViewPaymentsClick: () -> Unit = {},
    onBackToHomeClick: () -> Unit = {},
    paymentsViewModel: CustomerPaymentsViewModel = hiltViewModel(),
    bookingViewModel: CustomerBookingViewModel = hiltViewModel()
) {
    var selectedPaymentMethod by remember { mutableStateOf("UPI") }
    var selectedUpiApp by remember { mutableStateOf("Google Pay") }
    var isPaying by remember { mutableStateOf(false) }
    var showSuccessCard by remember { mutableStateOf(false) }

    var displayDate by remember { mutableStateOf(bookingDate) }
    var displayTime by remember { mutableStateOf(bookingTime) }

    val coroutineScope = rememberCoroutineScope()

    val handlePayClick: () -> Unit = {
        isPaying = true
        coroutineScope.launch {
            delay(600)
            isPaying = false
            // Exact same day and time when user completes payment
            val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
            val now = Date()
            displayDate = dateFormat.format(now)
            displayTime = timeFormat.format(now)

            val createdBookingId = if (bookingId.isNotBlank()) bookingId else "REQ-${System.currentTimeMillis().toString().takeLast(4)}"

            // Add payment record so it shows up in Profile -> Payments interface
            paymentsViewModel.addPayment(
                serviceName = serviceName,
                providerName = companyName,
                bookingId = createdBookingId,
                transactionId = "TXN_ESC_${System.currentTimeMillis()}",
                paymentMode = if (selectedPaymentMethod == "UPI") selectedUpiApp else selectedPaymentMethod,
                date = displayDate,
                time = displayTime,
                amount = totalAmount,
                status = "Successful",
                scheduledDate = displayDate,
                scheduledTime = displayTime
            )

            // Add booking record so it updates Total Bookings & Active Now dynamically on Home screen
            bookingViewModel.addBooking(
                Booking(
                    bookingId = createdBookingId,
                    companyName = companyName,
                    serviceName = serviceName,
                    bookingDate = displayDate,
                    bookingTime = displayTime,
                    arrivalDate = displayDate,
                    arrivalTime = displayTime,
                    status = "Confirmed",
                    totalAmount = totalAmount.toDouble()
                )
            )

            showSuccessCard = true
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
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
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = onBackToHomeClick,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .border(1.dp, LightGreenBorder, CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = DarkText,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Text(
                            text = "Complete Payment",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            ),
                            color = DarkText
                        )

                        Surface(
                            shape = RoundedCornerShape(50),
                            color = LightGreenSurface,
                            border = BorderStroke(0.5.dp, LightGreenBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = PrimaryGreen,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "Secure",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    ),
                                    color = PrimaryGreen
                                )
                            }
                        }
                    }
                }
            },
            bottomBar = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White,
                    shadowElevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = null,
                                tint = SubtitleText,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "100% Secure • Protected by Escrow • No hidden charges",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                                color = SubtitleText
                            )
                        }

                        Button(
                            onClick = handlePayClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PrimaryGreen,
                                contentColor = Color.White
                            )
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CreditCard,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Pay ₹$totalAmount Securely",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                )
                            }
                        }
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
                // ORDER SUMMARY CARD
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, LightGreenBorder, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        // Header banner
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(PrimaryGreen)
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = "ORDER SUMMARY",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    letterSpacing = 1.sp
                                ),
                                color = Color.White
                            )
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Service Item Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(LightGreenSurface),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Build,
                                        contentDescription = null,
                                        tint = PrimaryGreen,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = serviceName,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp
                                        ),
                                        color = DarkText
                                    )
                                    Text(
                                        text = "Booking ID: $bookingId • Provider: $companyName",
                                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                                        color = SubtitleText
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CalendarToday,
                                            contentDescription = null,
                                            tint = SubtitleText,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            text = "$displayDate at $displayTime",
                                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                                            color = SubtitleText
                                        )
                                    }
                                }
                            }

                            HorizontalDivider(color = LightGreenBorder)

                            // Pricing breakdown
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Service Charge", fontSize = 13.5.sp, color = SubtitleText)
                                Text(text = "₹$totalAmount", fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold, color = DarkText)
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Platform Fee", fontSize = 13.5.sp, color = SubtitleText)
                                Text(text = "FREE", fontSize = 13.5.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                            }

                            HorizontalDivider(color = LightGreenBorder)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Total Amount", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                Text(text = "₹$totalAmount", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                            }

                            // Escrow notice
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(LightGreenSurface)
                                    .border(0.5.dp, LightGreenBorder, RoundedCornerShape(10.dp))
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = PrimaryGreen,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "Payment held in escrow until job completion is verified by both parties.",
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                                    color = PrimaryGreen
                                )
                            }
                        }
                    }
                }

                // SELECT PAYMENT METHOD CARD
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, LightGreenBorder, RoundedCornerShape(16.dp)),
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
                            text = "Select Payment Method",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            ),
                            color = DarkText
                        )

                        // 2x2 Payment Method Grid
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                PaymentMethodItem(
                                    title = "UPI",
                                    iconType = "UPI",
                                    isSelected = selectedPaymentMethod == "UPI",
                                    onClick = { selectedPaymentMethod = "UPI" },
                                    modifier = Modifier.weight(1f)
                                )
                                PaymentMethodItem(
                                    title = "Credit / Debit Card",
                                    iconType = "Card",
                                    isSelected = selectedPaymentMethod == "Card",
                                    onClick = { selectedPaymentMethod = "Card" },
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                PaymentMethodItem(
                                    title = "Net Banking",
                                    iconType = "NetBanking",
                                    isSelected = selectedPaymentMethod == "NetBanking",
                                    onClick = { selectedPaymentMethod = "NetBanking" },
                                    modifier = Modifier.weight(1f)
                                )
                                PaymentMethodItem(
                                    title = "Wallet",
                                    iconType = "Wallet",
                                    isSelected = selectedPaymentMethod == "Wallet",
                                    onClick = { selectedPaymentMethod = "Wallet" },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        if (selectedPaymentMethod == "UPI") {
                            HorizontalDivider(color = LightGreenBorder)

                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "PAY VIA UPI APP",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        letterSpacing = 0.5.sp
                                    ),
                                    color = SubtitleText
                                )

                                // Vertical list of UPI apps with real vector logos
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    val upiApps = listOf("Google Pay", "PhonePe", "Paytm", "BHIM", "Enter UPI ID")

                                    upiApps.forEach { appName ->
                                        val isSelected = selectedUpiApp == appName
                                        Surface(
                                            onClick = { selectedUpiApp = appName },
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSelected) LightGreenSurface else Color.White,
                                            border = BorderStroke(
                                                width = if (isSelected) 1.5.dp else 0.5.dp,
                                                color = if (isSelected) PrimaryGreen else LightGreenBorder
                                            )
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                                ) {
                                                    UpiBrandLogo(name = appName)

                                                    Text(
                                                        text = appName,
                                                        style = MaterialTheme.typography.bodyMedium.copy(
                                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                            fontSize = 14.sp
                                                        ),
                                                        color = if (isSelected) PrimaryGreen else DarkText
                                                    )
                                                }

                                                // Selection radio / checkmark
                                                Box(
                                                    modifier = Modifier
                                                        .size(20.dp)
                                                        .clip(CircleShape)
                                                        .border(
                                                            width = 2.dp,
                                                            color = if (isSelected) PrimaryGreen else BorderColor,
                                                            shape = CircleShape
                                                        )
                                                        .background(if (isSelected) PrimaryGreen else Color.Transparent),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    if (isSelected) {
                                                        Box(
                                                            modifier = Modifier
                                                                .size(8.dp)
                                                                .clip(CircleShape)
                                                                .background(Color.White)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFFF8FAFC))
                                        .border(0.5.dp, BorderColor, RoundedCornerShape(8.dp))
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Info,
                                        contentDescription = null,
                                        tint = SubtitleText,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = "You will be redirected to $selectedUpiApp to complete the payment.",
                                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                                        color = SubtitleText
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Loading Overlay
        if (isPaying) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x80000000)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        CircularProgressIndicator(
                            color = PrimaryGreen,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = "Processing secure payment...",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = DarkText
                        )
                    }
                }
            }
        }

        // Payment Successful Overlay Card
        if (showSuccessCard) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x80000000)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(0.88f),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Success Checkmark Icon in Circle
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(LightGreenSurface),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Success",
                                tint = PrimaryGreen,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        // Title
                        Text(
                            text = "Payment Successful!",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 19.sp
                            ),
                            color = DarkText,
                            textAlign = TextAlign.Center
                        )

                        // Amount
                        Text(
                            text = "₹$totalAmount",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            ),
                            color = SubtitleText,
                            textAlign = TextAlign.Center
                        )

                        // Escrow Notice Box
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(LightGreenSurface)
                                .border(1.dp, LightGreenBorder, RoundedCornerShape(12.dp))
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = PrimaryGreen,
                                modifier = Modifier.size(18.dp)
                            )

                            Column(
                                verticalArrangement = Arrangement.spacedBy(1.dp)
                            ) {
                                Text(
                                    text = "Held in Escrow",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    ),
                                    color = PrimaryGreen
                                )
                                Text(
                                    text = "Your payment is securely held. Funds will be released to the provider only after both you and the worker confirm the job is complete.",
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                    color = SubtitleText
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        // Action Buttons
                        Button(
                            onClick = onViewBookingsClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(42.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PrimaryGreen,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = "View My Bookings",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            )
                        }

                        OutlinedButton(
                            onClick = onViewPaymentsClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(42.dp),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White,
                                contentColor = DarkText
                            )
                        ) {
                            Text(
                                text = "View Payments",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UpiBrandLogo(name: String) {
    val resId = when (name) {
        "Google Pay" -> R.drawable.ic_logo_google_pay
        "PhonePe" -> R.drawable.ic_logo_phonepe
        "Paytm" -> R.drawable.ic_logo_paytm
        "BHIM" -> R.drawable.ic_logo_bhim
        else -> null
    }

    if (resId != null) {
        Image(
            painter = painterResource(id = resId),
            contentDescription = name,
            modifier = Modifier.size(28.dp)
        )
    } else {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFFF1F5F9)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.QrCode,
                contentDescription = "QR",
                tint = DarkText,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
private fun PaymentMethodItem(
    title: String,
    iconType: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .border(
                width = if (isSelected) 1.5.dp else 0.5.dp,
                color = if (isSelected) PrimaryGreen else LightGreenBorder,
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) LightGreenSurface else Color.White
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (iconType == "UPI") {
                    Image(
                        painter = painterResource(id = R.drawable.ic_logo_upi),
                        contentDescription = "UPI Logo",
                        modifier = Modifier.size(38.dp)
                    )
                } else {
                    val (bgColor, iconColor) = when (iconType) {
                        "Card" -> Pair(Color(0xFF047D37), Color.White)
                        "NetBanking" -> Pair(Color(0xFF0284C7), Color.White)
                        else -> Pair(Color(0xFFF97316), Color.White)
                    }

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(bgColor),
                        contentAlignment = Alignment.Center
                    ) {
                        val vectorIcon = when (iconType) {
                            "Card" -> Icons.Outlined.CreditCard
                            "NetBanking" -> Icons.Outlined.AccountBalance
                            else -> Icons.Outlined.Wallet
                        }
                        Icon(
                            imageVector = vectorIcon,
                            contentDescription = title,
                            tint = iconColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        fontSize = 12.sp
                    ),
                    color = if (isSelected) PrimaryGreen else DarkText,
                    textAlign = TextAlign.Center
                )
            }

            if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .clip(CircleShape)
                        .background(PrimaryGreen)
                        .align(Alignment.TopEnd),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(11.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BookingConfirmationScreenPreview() {
    BookingConfirmationScreen()
}
