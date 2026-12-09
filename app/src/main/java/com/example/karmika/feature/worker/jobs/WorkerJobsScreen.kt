package com.example.karmika.feature.worker.jobs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.karmika.core.ui.designsystem.KarmikaDimensions
import com.example.karmika.feature.worker.jobs.components.JobsSearchAndFilterBar
import com.example.karmika.feature.worker.jobs.components.WorkerJobCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerJobsScreen(
    viewModel: WorkerJobsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    var isRefreshing by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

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
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            JobsSearchAndFilterBar(
                searchQuery = uiState.searchQuery,
                onSearchQueryChanged = viewModel::onSearchQueryChanged,
                selectedTab = uiState.selectedTab,
                onTabSelected = viewModel::onTabSelected,
                selectedTypeFilter = uiState.selectedTypeFilter,
                onTypeFilterSelected = viewModel::onTypeFilterSelected,
                selectedCityFilter = uiState.selectedCityFilter,
                onCityFilterSelected = viewModel::onCityFilterSelected,
                selectedSortOption = uiState.selectedSortOption,
                onSortSelected = viewModel::onSortSelected,
                totalCount = uiState.totalCount,
            )

            uiState.jobs.forEach { job ->
                WorkerJobCard(
                    job = job,
                    onApplyClick = {
                        // Handle apply to cooperative action
                    },
                )
            }
        }
    }
}
