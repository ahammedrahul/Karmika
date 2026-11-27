package com.example.karmika.feature.customer.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class HomeStatItem(
    val title: String,
    val value: String,
    val icon: ImageVector,
    val iconTint: Color,
    val iconBg: Color,
    val onClick: () -> Unit = {}
)

@Composable
fun HomeStatsSection(
    modifier: Modifier = Modifier,
    totalBookings: Int = 0,
    activeNow: Int = 0,
    savedServices: Int = 0,
    totalSpent: String = "₹0",
    onTotalBookingsClick: () -> Unit = {},
    onActiveNowClick: () -> Unit = {},
    onSavedServicesClick: () -> Unit = {},
    onTotalSpentClick: () -> Unit = {}
) {
    val statsRow1 = listOf(
        HomeStatItem(
            title = "Total Bookings",
            value = totalBookings.toString(),
            icon = Icons.Outlined.CalendarToday,
            iconTint = Color(0xFF16A34A),
            iconBg = Color(0xFFE8F7EE),
            onClick = onTotalBookingsClick
        ),
        HomeStatItem(
            title = "Active Now",
            value = activeNow.toString(),
            icon = Icons.Outlined.Schedule,
            iconTint = Color(0xFF0284C7),
            iconBg = Color(0xFFE8F0FF),
            onClick = onActiveNowClick
        )
    )

    val statsRow2 = listOf(
        HomeStatItem(
            title = "Saved Services",
            value = savedServices.toString(),
            icon = Icons.Outlined.Favorite,
            iconTint = Color(0xFFE11D48),
            iconBg = Color(0xFFFCE7F3),
            onClick = onSavedServicesClick
        ),
        HomeStatItem(
            title = "Total Spent",
            value = totalSpent,
            icon = Icons.Outlined.CreditCard,
            iconTint = Color(0xFF9333EA),
            iconBg = Color(0xFFF3E8FF),
            onClick = onTotalSpentClick
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Row 1: 2 Cards (Total Bookings & Active Now)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            statsRow1.forEach { item ->
                StatCard(
                    modifier = Modifier.weight(1f),
                    item = item
                )
            }
        }

        // Row 2: 2 Cards (Saved Services & Total Spent)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            statsRow2.forEach { item ->
                StatCard(
                    modifier = Modifier.weight(1f),
                    item = item
                )
            }
        }
    }
}

@Composable
private fun StatCard(
    modifier: Modifier = Modifier,
    item: HomeStatItem
) {
    Card(
        modifier = modifier
            .clickable { item.onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(14.dp))
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(item.iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = item.iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = item.value,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )

                Text(
                    text = item.title,
                    fontSize = 11.sp,
                    color = Color(0xFF64748B),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
