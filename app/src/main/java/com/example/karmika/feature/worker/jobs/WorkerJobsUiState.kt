package com.example.karmika.feature.worker.jobs

import com.example.karmika.feature.worker.jobs.components.JobItemModel

data class WorkerJobsUiState(
    val searchQuery: String = "",
    val selectedTab: Int = 0, // 0 = All Organizations, 1 = Available to Apply, 2 = Applied / Enrolled
    val selectedTypeFilter: String = "All",
    val selectedCityFilter: String = "All",
    val selectedSortOption: String = "Newest First",
    val totalCount: Int = 38,
    val jobs: List<JobItemModel> = listOf(
        JobItemModel(
            id = "1",
            title = "Apex Cooperative Services Ltd",
            type = "cooperative",
            description = "Premier cooperative labor provider across northern India.",
            location = "Chandigarh, Chandigarh (UT)"
        ),
        JobItemModel(
            id = "2",
            title = "ABC Skilled Workers Cooperative",
            type = "cooperative",
            description = "Empowering skilled tradespersons with fair job allocation.",
            location = "Chandigarh, Chandigarh (UT)"
        )
    ),
    val isLoading: Boolean = false
)
