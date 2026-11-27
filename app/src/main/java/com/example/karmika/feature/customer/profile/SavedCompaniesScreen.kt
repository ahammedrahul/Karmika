package com.example.karmika.feature.customer.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.karmika.feature.customer.home.components.RecommendedCompanyCard

@Composable
fun SavedCompaniesScreen(
    viewModel: SavedCompaniesViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {},
    onCompanyClick: (String) -> Unit = {},
    onBookNowClick: (String) -> Unit = onCompanyClick,
    onExploreClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SavedCompaniesContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onCompanyClick = onCompanyClick,
        onBookNowClick = onBookNowClick,
        onExploreClick = onExploreClick,
        onFavoriteClick = { companyId ->
            viewModel.toggleFavorite(companyId)
        }
    )
}

@Composable
fun SavedCompaniesContent(
    uiState: SavedCompaniesUiState,
    onBackClick: () -> Unit = {},
    onCompanyClick: (String) -> Unit = {},
    onBookNowClick: (String) -> Unit = onCompanyClick,
    onExploreClick: () -> Unit = {},
    onFavoriteClick: (String) -> Unit = {}
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF7FCF9)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top App Bar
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
                            .border(1.dp, Color(0xFFD9EDE2), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFF10251D),
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Saved Companies",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = Color(0xFF10251D)
                        )

                        Text(
                            text = if (uiState.savedCompanies.isEmpty()) "No saved companies"
                            else "${uiState.savedCompanies.size} saved company${if (uiState.savedCompanies.size > 1) "s" else ""}",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                            color = Color(0xFF718078)
                        )
                    }
                }
            }

            // Main Content Area
            if (uiState.savedCompanies.isEmpty()) {
                // Empty State
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE8F7EE)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Apartment,
                                contentDescription = null,
                                tint = Color(0xFF047D37),
                                modifier = Modifier.size(36.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "No Saved Companies",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = Color(0xFF0F172A)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Tap the heart icon on any company card to save it here for quick access later.",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 13.sp,
                                color = Color(0xFF64748B)
                            ),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = onExploreClick,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF047D37),
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = "Explore Companies",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            } else {
                // Saved Companies List
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(uiState.savedCompanies, key = { it.id }) { company ->
                        RecommendedCompanyCard(
                            companyName = company.name,
                            companyDescription = company.description,
                            location = company.location,
                            rating = company.rating,
                            reviewCount = company.reviewCount,
                            experience = company.experience,
                            startingPrice = company.startingPrice,
                            imageResId = company.imageResId,
                            isVerified = company.isVerified,
                            isFavoriteInitial = true,
                            onClick = { onCompanyClick(company.id) },
                            onBookNowClick = { onBookNowClick(company.id) },
                            onFavoriteClick = {
                                onFavoriteClick(company.id)
                            }
                        )
                    }
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun SavedCompaniesScreenPreview() {
    SavedCompaniesContent(
        uiState = SavedCompaniesUiState(
            savedCompanies = listOf(
                com.example.karmika.data.customer.model.SavedCompanyModel(
                    id = "comp_1",
                    name = "Karmika Home Experts",
                    description = "Cooperative service provider",
                    location = "Sector 17, Chandigarh",
                    rating = 4.9,
                    reviewCount = 184,
                    experience = "6+ years experience",
                    startingPrice = 299
                )
            )
        )
    )
}
