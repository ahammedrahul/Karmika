package com.example.karmika.feature.worker.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.karmika.R
import com.example.karmika.core.ui.designsystem.KarmikaColors
import com.example.karmika.core.ui.designsystem.KarmikaDimensions
import com.example.karmika.feature.worker.home.components.WorkerHomeStatsRow
import com.example.karmika.feature.worker.home.components.WorkerNewJobRequestsSection
import com.example.karmika.feature.worker.home.components.WorkerTodayScheduleCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerHomeScreen(
    viewModel: WorkerHomeViewModel = hiltViewModel(),
    onExploreJobs: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val currentUser by viewModel.currentUser.collectAsState()
    val homeState by viewModel.homeState.collectAsState()
    val scrollState = rememberScrollState()

    var isRefreshing by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val workerName = currentUser.fullName.ifBlank { "Rahul" }

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = {
            coroutineScope.launch {
                isRefreshing = true
                delay(1200)
                isRefreshing = false
            }
        },
        modifier = modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .verticalScroll(scrollState)
                .padding(horizontal = KarmikaDimensions.ScreenHorizontalPadding, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // =====================================================
            // 1. GREETING & PROFILE HEADER
            // =====================================================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Hello, $workerName 👋",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A),
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Find jobs, manage your work, and grow.",
                        fontSize = 13.sp,
                        color = Color(0xFF64748B),
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Profile Avatar Circle
                Surface(
                    modifier = Modifier.size(56.dp),
                    shape = CircleShape,
                    color = Color(0xFFE2E8F0),
                    border = BorderStroke(2.dp, KarmikaColors.Primary),
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = workerName.firstOrNull()?.uppercase() ?: "R",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = KarmikaColors.Primary,
                        )
                    }
                }
            }

            // =====================================================
            // 2. NEW JOBS AVAILABLE BANNER CARD (Placed before four cards)
            // =====================================================
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = Color.Transparent,
                border = BorderStroke(1.dp, Color(0xFFB5EAD7)),
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.workerheader),
                        contentDescription = null,
                        modifier = Modifier
                            .matchParentSize()
                            .clip(RoundedCornerShape(20.dp)),
                        contentScale = ContentScale.Crop,
                    )

                    // Semi-transparent white gradient overlay on the left for perfect text legibility
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(0.68f)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color.White.copy(alpha = 0.95f),
                                        Color.White.copy(alpha = 0.88f),
                                        Color.White.copy(alpha = 0.6f),
                                        Color.Transparent,
                                    )
                                )
                            )
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "New Jobs Available!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F172A),
                        )

                        Text(
                            text = "Apply to jobs that match your skills and location.",
                            fontSize = 12.sp,
                            lineHeight = 16.sp,
                            color = Color(0xFF334155),
                            fontWeight = FontWeight.SemiBold,
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Button(
                            onClick = onExploreJobs,
                            modifier = Modifier.height(40.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF059669),
                                contentColor = Color.White,
                            ),
                        ) {
                            Text(
                                text = "Explore Jobs",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    }
                }
            }

            // =====================================================
            // 3. DYNAMIC METRIC STATS CARDS ROW (Assigned Jobs, Available Jobs, Withdraw, Rating)
            // =====================================================
            WorkerHomeStatsRow(
                state = homeState,
                onAssignedJobsClick = onExploreJobs,
                onAvailableJobsClick = onExploreJobs,
                onWithdrawClick = {},
                onRatingClick = {},
            )

            // =====================================================
            // 4. TODAY'S SCHEDULE CARD
            // =====================================================
            WorkerTodayScheduleCard(
                hasScheduledJobs = false,
                onViewCalendarClick = {},
            )

            // =====================================================
            // 5. NEW JOB REQUESTS SECTION
            // =====================================================
            WorkerNewJobRequestsSection(
                onViewAllClick = onExploreJobs,
                onAcceptClick = { _ -> },
                onRejectClick = { _ -> },
            )
        }
    }
}
