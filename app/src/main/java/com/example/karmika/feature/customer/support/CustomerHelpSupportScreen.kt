package com.example.karmika.feature.customer.support

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.automirrored.outlined.Subject
import androidx.compose.material.icons.outlined.AddComment
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.ConfirmationNumber
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.karmika.core.ui.designsystem.KarmikaColors
import com.example.karmika.core.ui.designsystem.KarmikaTypography
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class HelpCategory(
    val id: String,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val cardBgColor: Color,
    val iconTint: Color,
    val arrowColor: Color
)

data class FaqItem(
    val question: String,
    val answer: String,
    val categoryId: String = "all"
)

private val CategoryList = listOf(
    HelpCategory(
        id = "bookings",
        title = "Bookings",
        description = "Issues with booking, rescheduling or cancellation",
        icon = Icons.Outlined.CalendarMonth,
        cardBgColor = Color(0xFFEFF6FF),
        iconTint = Color(0xFF2563EB),
        arrowColor = Color(0xFF3B82F6)
    ),
    HelpCategory(
        id = "payments",
        title = "Payments",
        description = "Payment methods, refunds and invoices",
        icon = Icons.Outlined.CreditCard,
        cardBgColor = Color(0xFFECFDF5),
        iconTint = Color(0xFF059669),
        arrowColor = Color(0xFF10B981)
    ),
    HelpCategory(
        id = "professionals",
        title = "Professionals",
        description = "Finding, saving or reporting professionals",
        icon = Icons.Outlined.Person,
        cardBgColor = Color(0xFFFFFBEB),
        iconTint = Color(0xFFD97706),
        arrowColor = Color(0xFFF59E0B)
    ),
    HelpCategory(
        id = "messages",
        title = "Messages",
        description = "Chat and communication support",
        icon = Icons.Outlined.ChatBubbleOutline,
        cardBgColor = Color(0xFFF3E8FF),
        iconTint = Color(0xFF7C3AED),
        arrowColor = Color(0xFF8B5CF6)
    ),
    HelpCategory(
        id = "account",
        title = "Account & Profile",
        description = "Login, account settings and personal details",
        icon = Icons.Outlined.Settings,
        cardBgColor = Color(0xFFFFF1F2),
        iconTint = Color(0xFFE11D48),
        arrowColor = Color(0xFFF43F5E)
    ),
    HelpCategory(
        id = "safety",
        title = "Safety & Trust",
        description = "Safety, verification and reporting issues",
        icon = Icons.Outlined.Security,
        cardBgColor = Color(0xFFF0FDF4),
        iconTint = Color(0xFF16A34A),
        arrowColor = Color(0xFF22C55E)
    )
)

private val FaqList = listOf(
    FaqItem(
        question = "How do I book a service?",
        answer = "To book a service, navigate to 'Book a Service' from the home dashboard or search menu. Choose your preferred service category, select a verified professional based on reviews and hourly rates, pick a convenient date & time slot, and confirm your booking request.",
        categoryId = "bookings"
    ),
    FaqItem(
        question = "How do I make a payment?",
        answer = "You can make payments securely using UPI, Credit/Debit cards, Net Banking, or Cash after service completion. All digital invoices are available in your Profile under Payment & Billing.",
        categoryId = "payments"
    ),
    FaqItem(
        question = "Can I cancel or reschedule a booking?",
        answer = "Yes, you can cancel or reschedule any upcoming booking free of charge up to 2 hours before the scheduled time slot from your 'Bookings' tab.",
        categoryId = "bookings"
    ),
    FaqItem(
        question = "How do I save a professional?",
        answer = "When viewing a professional's profile, click the bookmark or heart icon to add them to your Saved Professionals list for fast future rebooking.",
        categoryId = "professionals"
    ),
    FaqItem(
        question = "What if I'm not satisfied with the service?",
        answer = "Karmika offers a 100% Cooperative Satisfaction Guarantee. If you are unsatisfied, submit a complaint within 48 hours and our support team will arrange a free re-service or process a refund.",
        categoryId = "safety"
    ),
    FaqItem(
        question = "How do I get a refund?",
        answer = "Refunds for eligible cancelled bookings are automatically initiated back to your original payment method within 3–5 business days.",
        categoryId = "payments"
    )
)

@Composable
fun CustomerHelpSupportScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    var searchQuery by remember { mutableStateOf("") }
    var expandedFaqIndex by remember { mutableIntStateOf(0) }
    var selectedCategory by remember { mutableStateOf("all") }
    var showTicketDialog by remember { mutableStateOf(false) }

    val filteredFaqs = FaqList.filter { faq ->
        (selectedCategory == "all" || faq.categoryId == selectedCategory) &&
                (searchQuery.isBlank() ||
                        faq.question.contains(searchQuery, ignoreCase = true) ||
                        faq.answer.contains(searchQuery, ignoreCase = true))
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // =====================================================
            // COMPACT TOP HEADER ROW (BACK ARROW + TITLE)
            // =====================================================
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = KarmikaColors.LightTextPrimary
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "Help & Support",
                    style = KarmikaTypography.Heading2.copy(fontSize = 18.sp),
                    color = KarmikaColors.LightTextPrimary
                )
            }

            // =====================================================
            // 1. HELP CATEGORIES CARDS (AUTO-SLIDING HORIZONTAL CAROUSEL)
            // =====================================================
            val configuration = LocalConfiguration.current
            val screenWidth = configuration.screenWidthDp.dp
            val cardWidth = (screenWidth - 42.dp) / 2

            val startIndex = Int.MAX_VALUE / 2 - ((Int.MAX_VALUE / 2) % CategoryList.size)
            val pagerState = rememberPagerState(initialPage = startIndex) { Int.MAX_VALUE }

            LaunchedEffect(pagerState) {
                while (true) {
                    delay(3000)
                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                }
            }

            HorizontalPager(
                state = pagerState,
                pageSize = PageSize.Fixed(cardWidth),
                pageSpacing = 10.dp,
                modifier = Modifier.fillMaxWidth()
            ) { page ->
                val categoryIndex = page % CategoryList.size
                val category = CategoryList[categoryIndex]

                CategoryCard(
                    category = category,
                    isSelected = selectedCategory == category.id,
                    onClick = {
                        selectedCategory = if (selectedCategory == category.id) "all" else category.id
                    },
                    modifier = Modifier.width(cardWidth)
                )
            }

            // =====================================================
            // 2. FREQUENTLY ASKED QUESTIONS SECTION
            // =====================================================
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Frequently Asked Questions",
                            style = KarmikaTypography.Heading2.copy(fontSize = 17.sp),
                            color = Color(0xFF0F172A)
                        )
                        Text(
                            text = "Find quick answers to common questions.",
                            style = KarmikaTypography.BodySmall.copy(fontSize = 12.sp),
                            color = Color(0xFF64748B)
                        )
                    }

                    TextButton(
                        onClick = {
                            selectedCategory = "all"
                            searchQuery = ""
                        }
                    ) {
                        Text(
                            text = "View All FAQs →",
                            style = KarmikaTypography.Label.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
                            color = KarmikaColors.Primary
                        )
                    }
                }

                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = "Search help articles or questions...",
                            fontSize = 13.sp,
                            color = Color(0xFF94A3B8)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = "Search",
                            tint = Color(0xFF94A3B8),
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = KarmikaColors.Primary,
                        unfocusedBorderColor = Color(0xFFE2E8F0),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                // FAQ Accordions
                if (filteredFaqs.isEmpty()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Text(
                            text = "No FAQs found matching your search. Try another query or raise a support ticket below.",
                            style = KarmikaTypography.BodyMedium.copy(fontSize = 13.sp),
                            color = Color(0xFF64748B),
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    filteredFaqs.forEachIndexed { index, faq ->
                        val isExpanded = expandedFaqIndex == index

                        FaqAccordionItem(
                            faq = faq,
                            isExpanded = isExpanded,
                            onToggle = {
                                expandedFaqIndex = if (isExpanded) -1 else index
                            }
                        )
                    }
                }
            }

            // =====================================================
            // 3. ENHANCED "RAISE A TICKET" & CONTACT CARD
            // =====================================================
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Header with Icon Badge
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(KarmikaColors.PrimaryLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ConfirmationNumber,
                                contentDescription = "Support Ticket",
                                tint = KarmikaColors.Primary,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "Raise a Support Ticket",
                                style = KarmikaTypography.Heading2.copy(fontSize = 16.sp),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F172A)
                            )
                            Text(
                                text = "Facing an issue? Submit a ticket and our team will resolve it promptly.",
                                style = KarmikaTypography.BodySmall.copy(fontSize = 12.sp, lineHeight = 16.sp),
                                color = Color(0xFF64748B)
                            )
                        }
                    }

                    // Primary Button to open Raise Ticket modal
                    Button(
                        onClick = { showTicketDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = KarmikaColors.Primary,
                            contentColor = Color.White
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.AddComment,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "+ Raise New Support Ticket",
                            style = KarmikaTypography.Label.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "Or contact us directly via:",
                        style = KarmikaTypography.Label.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold),
                        color = Color(0xFF94A3B8)
                    )

                    // Contact Channels List
                    ContactOptionItem(
                        icon = Icons.Outlined.ChatBubbleOutline,
                        title = "Live Chat",
                        subtitle = "Instant assistant with support team",
                        onClick = {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Live chat support connecting...")
                            }
                        }
                    )

                    ContactOptionItem(
                        icon = Icons.Outlined.Email,
                        title = "Email Support",
                        subtitle = "support@karmika.com",
                        onClick = {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:support@karmika.com")
                                putExtra(Intent.EXTRA_SUBJECT, "Customer Inquiry - Karmika App")
                            }
                            runCatching { context.startActivity(intent) }
                        }
                    )

                    ContactOptionItem(
                        icon = Icons.Outlined.Phone,
                        title = "Helpline Call",
                        subtitle = "+91 98765 43210 (Mon – Sat, 9 AM – 6 PM)",
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL).apply {
                                data = Uri.parse("tel:+919876543210")
                            }
                            runCatching { context.startActivity(intent) }
                        }
                    )
                }
            }

            // =====================================================
            // 4. SYSTEM STATUS INDICATOR CARD
            // =====================================================
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFF0FDF4),
                border = BorderStroke(1.dp, Color(0xFFDCFCE7))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF10B981))
                        )
                        Text(
                            text = "Support Status",
                            style = KarmikaTypography.Label.copy(fontSize = 12.sp),
                            color = Color(0xFF047857)
                        )
                    }

                    Text(
                        text = "● All Systems Operational",
                        style = KarmikaTypography.Heading3.copy(fontSize = 15.sp),
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF065F46)
                    )

                    Text(
                        text = "Our services are running smoothly.",
                        style = KarmikaTypography.BodySmall.copy(fontSize = 12.sp),
                        color = Color(0xFF047857)
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "View System Status →",
                        style = KarmikaTypography.Label.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
                        color = Color(0xFF047857),
                        modifier = Modifier.clickable {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("All Karmika cooperative services operational.")
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }

    if (showTicketDialog) {
        RaiseTicketDialog(
            onDismiss = { showTicketDialog = false },
            onSubmit = { ticketSubject, _ ->
                showTicketDialog = false
                coroutineScope.launch {
                    snackbarHostState.showSnackbar("Ticket '$ticketSubject' submitted successfully! ID: TCK-${System.currentTimeMillis() % 10000}")
                }
            }
        )
    }
}

@Composable
private fun CategoryCard(
    category: HelpCategory,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) KarmikaColors.Primary else Color(0xFFE2E8F0),
                shape = RoundedCornerShape(12.dp)
            ),
        color = category.cardBgColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 9.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = category.icon,
                        contentDescription = category.title,
                        tint = category.iconTint,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = category.arrowColor,
                    modifier = Modifier.size(13.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = category.title,
                style = KarmikaTypography.Heading3.copy(fontSize = 13.sp),
                color = Color(0xFF0F172A),
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = category.description,
                style = KarmikaTypography.BodySmall.copy(fontSize = 10.sp, lineHeight = 13.sp),
                color = Color(0xFF64748B),
                maxLines = 2
            )
        }
    }
}

@Composable
private fun FaqAccordionItem(
    faq: FaqItem,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        label = "arrowRotation"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = 1.dp,
                color = if (isExpanded) KarmikaColors.Primary.copy(alpha = 0.5f) else Color(0xFFE2E8F0),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onToggle() },
        color = Color.White,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = faq.question,
                    style = KarmikaTypography.Heading3.copy(fontSize = 14.sp),
                    color = if (isExpanded) KarmikaColors.Primary else Color(0xFF0F172A),
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = Color(0xFF64748B),
                    modifier = Modifier
                        .size(20.dp)
                        .rotate(rotation)
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = faq.answer,
                        style = KarmikaTypography.BodyMedium.copy(fontSize = 12.sp, lineHeight = 18.sp),
                        color = Color(0xFF475569)
                    )
                }
            }
        }
    }
}

@Composable
private fun ContactOptionItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable { onClick() },
        color = Color(0xFFF8FAFC),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, Color(0xFFF1F5F9))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = KarmikaColors.Primary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Column {
                    Text(
                        text = title,
                        style = KarmikaTypography.Heading3.copy(fontSize = 13.sp),
                        color = Color(0xFF0F172A)
                    )
                    Text(
                        text = subtitle,
                        style = KarmikaTypography.BodySmall.copy(fontSize = 11.sp),
                        color = Color(0xFF64748B)
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color(0xFF94A3B8),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RaiseTicketDialog(
    onDismiss: () -> Unit,
    onSubmit: (subject: String, message: String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("Booking Issue") }
    var priority by remember { mutableStateOf("Normal") }
    var subject by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val categories = listOf("Booking Issue", "Payment & Refund", "Worker Complaint", "General Query")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(KarmikaColors.PrimaryLight),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ConfirmationNumber,
                        contentDescription = null,
                        tint = KarmikaColors.Primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Text(
                    text = "Raise Support Ticket",
                    style = KarmikaTypography.Heading2.copy(fontSize = 18.sp),
                    color = Color(0xFF0F172A)
                )
            }
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Select issue type and describe your concern. Our team will review it shortly.",
                    style = KarmikaTypography.BodySmall.copy(fontSize = 12.sp, lineHeight = 16.sp),
                    color = Color(0xFF64748B)
                )

                // Category Selection Pills
                Text(
                    text = "Issue Category",
                    style = KarmikaTypography.Label.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
                    color = Color(0xFF334155)
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    categories.forEach { category ->
                        val isSelected = selectedCategory == category
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { selectedCategory = category },
                            color = if (isSelected) KarmikaColors.Primary else Color(0xFFF1F5F9),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Text(
                                text = category,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.White else Color(0xFF475569),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Priority Selection
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Priority Level:",
                        style = KarmikaTypography.Label.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
                        color = Color(0xFF334155)
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Normal", "Urgent").forEach { p ->
                            val isSelected = priority == p
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { priority = p },
                                color = if (isSelected) {
                                    if (p == "Urgent") Color(0xFFFEE2E2) else KarmikaColors.PrimaryLight
                                } else Color(0xFFF8FAFC),
                                border = BorderStroke(
                                    1.dp,
                                    if (isSelected) {
                                        if (p == "Urgent") Color(0xFFEF4444) else KarmikaColors.Primary
                                    } else Color(0xFFE2E8F0)
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Text(
                                    text = p,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) {
                                        if (p == "Urgent") Color(0xFFDC2626) else KarmikaColors.Primary
                                    } else Color(0xFF64748B),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                // Subject Field
                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text("Subject", fontSize = 12.sp) },
                    placeholder = { Text("e.g. Issue with booking payment refund", fontSize = 12.sp) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.Subject,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = Color(0xFF94A3B8)
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = KarmikaColors.Primary,
                        unfocusedBorderColor = Color(0xFFCBD5E1)
                    )
                )

                // Description Field
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Detailed Description", fontSize = 12.sp) },
                    placeholder = { Text("Describe the problem or query in detail...", fontSize = 12.sp) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = KarmikaColors.Primary,
                        unfocusedBorderColor = Color(0xFFCBD5E1)
                    )
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (subject.isNotBlank() && message.isNotBlank()) {
                        onSubmit("[$selectedCategory - $priority] $subject", message)
                    }
                },
                enabled = subject.isNotBlank() && message.isNotBlank(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KarmikaColors.Primary)
            ) {
                Text("Submit Ticket →", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color(0xFF64748B), fontSize = 13.sp)
            }
        }
    )
}
