package com.example.karmika.feature.worker.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.core.data.session.CurrentUserData
import com.example.karmika.core.data.session.UserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class WorkerHomeViewModel @Inject constructor(
    userSession: UserSession
) : ViewModel() {

    val currentUser: StateFlow<CurrentUserData> = userSession.currentUser
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CurrentUserData()
        )

    private val _homeState = MutableStateFlow(WorkerHomeUiState())
    val homeState: StateFlow<WorkerHomeUiState> = _homeState.asStateFlow()
}
