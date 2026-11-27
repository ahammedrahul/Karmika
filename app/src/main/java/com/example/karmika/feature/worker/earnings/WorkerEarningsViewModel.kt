package com.example.karmika.feature.worker.earnings

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class WorkerEarningsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(WorkerEarningsUiState())
    val uiState: StateFlow<WorkerEarningsUiState> = _uiState.asStateFlow()

    fun onPeriodChanged(period: String) {
        _uiState.value = _uiState.value.copy(selectedPeriod = period)
    }
}
