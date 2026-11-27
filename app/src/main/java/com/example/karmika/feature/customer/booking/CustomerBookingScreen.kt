package com.example.karmika.feature.customer.booking

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EventBusy
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.karmika.core.ui.designsystem.KarmikaColors
import com.example.karmika.core.ui.designsystem.KarmikaTypography
import com.example.karmika.domain.customer.model.Booking

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CustomerBookingScreen(
    viewModel: CustomerBookingViewModel = hiltViewModel()
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedBooking by remember { mutableStateOf<Booking?>(null) }

    val bookings by viewModel.bookings.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val handleContactClick: (Booking) -> Unit = { booking ->
        val phoneNumber = "18005276452"
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phoneNumber")
        }
        context.startActivity(intent)
    }

    val handleMarkCompleteClick: (Booking) -> Unit = { booking ->
        viewModel.markComplete(booking.bookingId)
    }

    // Counts for tabs (All, Upcoming, Processing, Completed, Cancelled)
    val allCount = bookings.size
    val upcomingCount = bookings.count { it.status.equals("Confirmed", true) || it.status.equals("Pending", true) }
    val processingCount = bookings.count { it.status.equals("Pending", true) || it.status.equals("Processing", true) }
    val completedCount = bookings.count { it.status.equals("Completed", true) }
    val cancelledCount = bookings.count { it.status.equals("Cancelled", true) }

    AnimatedContent(
        targetState = selectedBooking,
        transitionSpec = {
            if (targetState != null) {
                (slideInHorizontally { width -> width } + fadeIn() + scaleIn(initialScale = 0.95f))
                    .togetherWith(slideOutHorizontally { width -> -width / 4 } + fadeOut())
            } else {
                (slideInHorizontally { width -> -width / 4 } + fadeIn())
                    .togetherWith(slideOutHorizontally { width -> width } + fadeOut() + scaleOut(targetScale = 0.95f))
            }
        },
        label = "BookingDetailsTransition"
    ) { currentBooking ->
        if (currentBooking != null) {
            BookingDetailsScreen(
                booking = currentBooking,
                onBackClick = { selectedBooking = null }
            )
        } else {
            val filteredBookings = bookings.filter { booking ->
                val matchesTab = when (selectedTabIndex) {
                    0 -> true // All
                    1 -> booking.status.equals("Confirmed", true) || booking.status.equals("Pending", true) // Upcoming
                    2 -> booking.status.equals("Pending", true) || booking.status.equals("Processing", true) // Processing
                    3 -> booking.status.equals("Completed", true) // Completed
                    4 -> booking.status.equals("Cancelled", true) // Cancelled
                    else -> true
                }
                val matchesSearch = searchQuery.isBlank() ||
                        booking.serviceName.contains(searchQuery, ignoreCase = true) ||
                        booking.companyName.contains(searchQuery, ignoreCase = true) ||
                        booking.bookingId.contains(searchQuery, ignoreCase = true)

                matchesTab && matchesSearch
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8FAFC)),
                contentPadding = PaddingValues(bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // ==========================================================
                // 1. HEADING & SEARCH BAR (SCROLLS AWAY WHEN SCROLLING DOWN)
                // ==========================================================
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(1.dp)
                            ) {
                                Text(
                                    text = "My Bookings",
                                    style = KarmikaTypography.Heading2.copy(fontSize = 17.sp),
                                    color = Color(0xFF0F172A)
                                )
                                Text(
                                    text = "Track, manage, and view your service requests",
                                    style = KarmikaTypography.BodySmall.copy(fontSize = 11.sp),
                                    color = Color(0xFF64748B)
                                )
                            }

                            // Search Bar
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                placeholder = {
                                    Text(
                                        text = "Search by service, provider, or ID...",
                                        fontSize = 12.sp,
                                        color = Color(0xFF94A3B8)
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.Search,
                                        contentDescription = "Search",
                                        tint = Color(0xFF94A3B8),
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(46.dp),
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 12.sp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = KarmikaColors.Primary,
                                    unfocusedBorderColor = Color(0xFFE2E8F0),
                                    focusedContainerColor = Color(0xFFF8FAFC),
                                    unfocusedContainerColor = Color(0xFFF8FAFC)
                                )
                            )
                        }
                    }
                }

                // ==========================================================
                // 2. STICKY HEADER FOR TABS (ANIMATED & STICKS TO TOP)
                // ==========================================================
                stickyHeader {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        shadowElevation = 2.dp
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            ScrollableTabRow(
                                selectedTabIndex = selectedTabIndex,
                                modifier = Modifier.fillMaxWidth(),
                                containerColor = Color.White,
                                contentColor = KarmikaColors.Primary,
                                edgePadding = 0.dp,
                                divider = {},
                                indicator = { tabPositions ->
                                    if (selectedTabIndex < tabPositions.size) {
                                        TabRowDefaults.SecondaryIndicator(
                                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                                            height = 3.dp,
                                            color = KarmikaColors.Primary
                                        )
                                    }
                                }
                            ) {
                                val tabs = listOf(
                                    "All" to allCount,
                                    "Upcoming" to upcomingCount,
                                    "Processing" to processingCount,
                                    "Completed" to completedCount,
                                    "Cancelled" to cancelledCount
                                )

                                tabs.forEachIndexed { index, (label, count) ->
                                    val isSelected = selectedTabIndex == index

                                    Tab(
                                        selected = isSelected,
                                        onClick = { selectedTabIndex = index },
                                        modifier = Modifier
                                            .wrapContentHeight()
                                            .padding(vertical = 0.dp),
                                        text = null,
                                        icon = {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp)
                                            ) {
                                                Text(
                                                    text = label,
                                                    style = KarmikaTypography.Label.copy(
                                                        fontSize = 12.sp,
                                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                                    ),
                                                    color = if (isSelected) KarmikaColors.Primary else Color(0xFF64748B),
                                                    maxLines = 1
                                                )

                                                Box(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(8.dp))
                                                        .background(
                                                            if (isSelected) KarmikaColors.PrimaryLight else Color(0xFFF1F5F9)
                                                        )
                                                        .padding(horizontal = 5.dp, vertical = 1.dp),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        text = count.toString(),
                                                        fontSize = 10.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = if (isSelected) KarmikaColors.Primary else Color(0xFF64748B),
                                                        maxLines = 1
                                                    )
                                                }
                                            }
                                        }
                                    )
                                }
                            }

                            HorizontalDivider(
                                thickness = 1.dp,
                                color = Color(0xFFE2E8F0)
                            )
                        }
                    }
                }

                // ==========================================================
                // 3. BOOKINGS CARDS OR EMPTY STATE
                // ==========================================================
                if (filteredBookings.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp, horizontal = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            EmptyBookingMessage(
                                tabName = when (selectedTabIndex) {
                                    0 -> "bookings"
                                    1 -> "upcoming"
                                    2 -> "processing"
                                    3 -> "completed"
                                    else -> "cancelled"
                                },
                                onClearSearch = { searchQuery = "" }
                            )
                        }
                    }
                } else {
                    items(
                        items = filteredBookings,
                        key = { it.bookingId }
                    ) { booking ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            BookingCard(
                                booking = booking,
                                onViewDetailsClick = { selectedBooking = it },
                                onContactClick = handleContactClick,
                                onMarkCompleteClick = handleMarkCompleteClick
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyBookingMessage(
    tabName: String,
    onClearSearch: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE6F4EA)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.EventBusy,
                    contentDescription = null,
                    tint = KarmikaColors.Primary,
                    modifier = Modifier.size(36.dp)
                )
            }

            Text(
                text = "No $tabName bookings found",
                style = KarmikaTypography.Heading2.copy(fontSize = 18.sp),
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A)
            )

            Text(
                text = "You don't have any $tabName bookings matching your criteria.",
                style = KarmikaTypography.BodyMedium.copy(fontSize = 13.sp),
                color = Color(0xFF64748B)
            )

            Button(
                onClick = onClearSearch,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = KarmikaColors.Primary,
                    contentColor = Color.White
                )
            ) {
                Text("Clear Filters", fontWeight = FontWeight.Bold)
            }
        }
    }
}
