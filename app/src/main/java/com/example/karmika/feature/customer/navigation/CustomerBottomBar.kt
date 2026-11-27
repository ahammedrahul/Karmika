package com.example.karmika.feature.customer.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.karmika.app.navigation.KarmikaRoute

private val PrimaryGreen = Color(0xFF00966D)
private val UnselectedGray = Color(0xFF71829D)

@Composable
fun CustomerBottomBar(
    currentRoute: String?,
    onHomeClick: () -> Unit,
    onBookingClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        color = Color.White,
        tonalElevation = 0.dp,
        shadowElevation = 2.dp,
        border = BorderStroke(0.5.dp, Color(0xFFE2E8F0))
    ) {
        NavigationBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            containerColor = Color.White,
            tonalElevation = 0.dp
        ) {
            val itemColors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryGreen,
                selectedTextColor = PrimaryGreen,
                indicatorColor = Color.Transparent,
                unselectedIconColor = UnselectedGray,
                unselectedTextColor = UnselectedGray
            )

            // =================================================
            // HOME
            // =================================================
            NavigationBarItem(
                selected = currentRoute == KarmikaRoute.CustomerHome.route,
                onClick = onHomeClick,
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.Home,
                        contentDescription = "Home",
                        modifier = Modifier.size(28.dp)
                    )
                },
                alwaysShowLabel = false,
                colors = itemColors
            )

            // =================================================
            // BOOKINGS
            // =================================================
            NavigationBarItem(
                selected = currentRoute == KarmikaRoute.CustomerBooking.route,
                onClick = onBookingClick,
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.CalendarMonth,
                        contentDescription = "Bookings",
                        modifier = Modifier.size(28.dp)
                    )
                },
                alwaysShowLabel = false,
                colors = itemColors
            )

            // =================================================
            // PROFILE
            // =================================================
            NavigationBarItem(
                selected = currentRoute == KarmikaRoute.CustomerProfile.route,
                onClick = onProfileClick,
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = "Profile",
                        modifier = Modifier.size(28.dp)
                    )
                },
                alwaysShowLabel = false,
                colors = itemColors
            )
        }
    }
}
