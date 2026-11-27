package com.example.karmika.feature.worker.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.core.data.session.UserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WorkerProfileViewModel @Inject constructor(
    private val userSession: UserSession
) : ViewModel() {

    private val _uiState = MutableStateFlow(WorkerProfileUiState())
    val uiState: StateFlow<WorkerProfileUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userSession.currentUser.collect { user ->
                if (user.fullName.isNotBlank()) {
                    _uiState.value = _uiState.value.copy(
                        fullName = user.fullName
                    )
                }
            }
        }
    }

    fun logout() {
        userSession.clear()
    }
}
