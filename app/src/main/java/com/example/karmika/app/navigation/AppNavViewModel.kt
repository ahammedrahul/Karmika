package com.example.karmika.app.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.core.data.network.KarmikaApi
import com.example.karmika.core.data.session.UserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppNavViewModel @Inject constructor(
    val userSession: UserSession,
    private val karmikaApi: KarmikaApi,
) : ViewModel() {

    fun refreshOnboardingStatus(onComplete: () -> Unit) {
        viewModelScope.launch {
            val session = userSession.currentUser.value
            if (session.token.isNullOrBlank()) {
                onComplete()
                return@launch
            }
            try {
                val response = karmikaApi.getOnboardingStatus()
                val status = response.data
                if (response.success && status != null) {
                    userSession.updateUser(
                        role = status.role,
                        onboardingCompleted = status.onboardingCompleted,
                    )
                }
            } catch (_: Exception) {
                // Keep the cached session if the status endpoint is temporarily unavailable.
            }
            onComplete()
        }
    }
}
