package com.example.karmika.feature.worker.jobs

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class WorkerJobsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(WorkerJobsUiState())
    val uiState: StateFlow<WorkerJobsUiState> = _uiState.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun onTabSelected(tabIndex: Int) {
        _uiState.value = _uiState.value.copy(selectedTab = tabIndex)
    }

    fun onTypeFilterSelected(type: String) {
        _uiState.value = _uiState.value.copy(selectedTypeFilter = type)
    }

    fun onCityFilterSelected(city: String) {
        _uiState.value = _uiState.value.copy(selectedCityFilter = city)
    }

    fun onSortSelected(sort: String) {
        _uiState.value = _uiState.value.copy(selectedSortOption = sort)
    }
}
