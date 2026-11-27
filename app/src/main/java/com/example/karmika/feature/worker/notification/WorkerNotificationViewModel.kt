package com.example.karmika.feature.worker.notification

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class WorkerNotificationViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(WorkerNotificationUiState())
    val uiState: StateFlow<WorkerNotificationUiState> = _uiState.asStateFlow()

    fun markAllAsRead() {
        val updated = _uiState.value.notifications.map { it.copy(isRead = true) }
        _uiState.value = _uiState.value.copy(notifications = updated)
    }

    fun onCategorySelected(category: String) {
        _uiState.value = _uiState.value.copy(selectedCategory = category)
    }

    fun clearNotifications() {
        _uiState.value = _uiState.value.copy(notifications = emptyList())
    }
}
