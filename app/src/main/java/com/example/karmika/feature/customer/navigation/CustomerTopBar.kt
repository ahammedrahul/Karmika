package com.example.karmika.feature.customer.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.karmika.R
import com.example.karmika.core.ui.designsystem.KarmikaColors
import com.example.karmika.core.ui.designsystem.KarmikaTypography

@Composable
fun CustomerTopBar(
    onNotificationClick: () -> Unit,
    showSearchBar: Boolean = false,
    searchBar: @Composable () -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .statusBarsPadding(),
        color = Color.White,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
        ) {
            // =================================================
            // MAIN TOP BAR
            // =================================================

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(
                        horizontal = 16.dp,
                        vertical = 10.dp
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // =================================================
                // KARMIKA BRAND + REAL LOGO IMAGE
                // =================================================

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = "Karmika Logo",
                        modifier = Modifier.size(32.dp)
                    )

                    Column {
                        Text(
                            text = "Karmika",
                            style = KarmikaTypography.Heading3.copy(fontSize = 18.sp),
                            fontWeight = FontWeight.Bold,
                            color = KarmikaColors.Primary
                        )
                        Text(
                            text = "Cooperative Service Marketplace",
                            style = KarmikaTypography.BodySmall.copy(fontSize = 10.sp),
                            color = KarmikaColors.LightTextSecondary
                        )
                    }
                }

                // =================================================
                // NOTIFICATION BUTTON
                // =================================================

                IconButton(
                    onClick = onNotificationClick,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(KarmikaColors.LightSurfaceVariant)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.NotificationsNone,
                        contentDescription = "Notifications",
                        tint = KarmikaColors.LightTextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // =================================================
            // COLLAPSED SEARCH BAR
            // =================================================

            AnimatedVisibility(
                visible = showSearchBar,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    searchBar()
                }
            }

            // =================================================
            // SUBTLE BOTTOM BORDER / DIVIDER
            // =================================================
            HorizontalDivider(
                thickness = 0.5.dp,
                color = Color(0xFFE2E8F0)
            )
        }
    }
}
