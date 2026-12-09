package com.example.karmika.feature.company.profile.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CompanyProfileCard(
    modifier: Modifier = Modifier,
    organizationName: String = "Company",
    description: String = "Building Communities Through Collaborative Work",
    city: String = "Chandigarh",
    state: String = "Punjab",
    registeredLabel: String = "Registered · 2022",
    workerCount: Int = 42,
    rating: String = "4.8",
    reviewCount: Int = 124,
    serviceCategories: List<String> = listOf("Construction", "Cleaning", "Maintenance", "Electrical", "Plumbing"),
    onProfileImageClick: () -> Unit = {},
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color(0xFFEFFBF5),
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 0.dp,
        border = BorderStroke(1.dp, Color(0xFFE2F7EB)),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                // Profile Avatar Box with Camera Button
                Box(
                    modifier = Modifier.size(92.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(86.dp)
                            .background(Color(0xFF0D8A56), RoundedCornerShape(20.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = organizationName.firstOrNull()?.uppercase() ?: "C",
                            color = Color.White,
                            fontSize = 38.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    // Camera Icon Badge
                    Surface(
                        onClick = onProfileImageClick,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(32.dp),
                        shape = CircleShape,
                        color = Color.White,
                        shadowElevation = 3.dp,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.CameraAlt,
                                contentDescription = "Change company photo",
                                tint = Color(0xFF334155),
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }

                Spacer(Modifier.width(12.dp))

                // Company Details Column
                Column(
                    modifier = Modifier.weight(1f),
                ) {
                    // Name & Verified Badge
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = organizationName,
                            modifier = Modifier.weight(1f, fill = false),
                            color = Color(0xFF0F172A),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(Modifier.width(5.dp))
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified company",
                            tint = Color(0xFF10B981),
                            modifier = Modifier.size(19.dp),
                        )
                    }

                    Spacer(Modifier.height(2.dp))

                    // Description
                    Text(
                        text = description,
                        color = Color(0xFF475569),
                        fontSize = 12.sp,
                        lineHeight = 15.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )

                    Spacer(Modifier.height(8.dp))

                    // Location & Registered
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ProfileDetailItem(
                            icon = Icons.Default.LocationOn,
                            iconTint = Color(0xFF059669),
                            value = "$city, $state",
                            modifier = Modifier.weight(1.1f),
                        )
                        ProfileDetailItem(
                            icon = Icons.Outlined.CalendarMonth,
                            iconTint = Color(0xFF059669),
                            value = registeredLabel,
                            modifier = Modifier.weight(1f),
                        )
                    }

                    Spacer(Modifier.height(6.dp))

                    // Workers & Rating
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ProfileDetailItem(
                            icon = Icons.Default.People,
                            iconTint = Color(0xFF059669),
                            value = "$workerCount Workers",
                            modifier = Modifier.weight(1.1f),
                        )
                        ProfileDetailItem(
                            icon = Icons.Default.Star,
                            iconTint = Color(0xFFF59E0B),
                            value = "$rating ($reviewCount reviews)",
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // Service Category Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                serviceCategories.take(4).forEach { category ->
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFFD6F5E5),
                    ) {
                        Text(
                            text = category,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                            color = Color(0xFF046C44),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                        )
                    }
                }
                if (serviceCategories.size > 4) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFFD6F5E5),
                    ) {
                        Text(
                            text = "+${serviceCategories.size - 4}",
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                            color = Color(0xFF046C44),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileDetailItem(
    icon: ImageVector,
    iconTint: Color,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(15.dp),
        )
        Spacer(Modifier.width(3.dp))
        Text(
            text = value,
            color = Color(0xFF1E293B),
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
