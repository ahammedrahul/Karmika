package com.example.karmika.feature.customer.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.core.data.session.UserSession
import com.example.karmika.data.customer.repository.SavedCompaniesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CustomerProfileViewModel @Inject constructor(
    private val userSession: UserSession,
    private val savedCompaniesRepository: SavedCompaniesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CustomerProfileUiState())
    val uiState: StateFlow<CustomerProfileUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userSession.currentUser.collect { user ->
                val locationParts = listOfNotNull(
                    user.city.ifBlank { null },
                    user.state.ifBlank { null }
                )
                val location = if (locationParts.isNotEmpty()) {
                    locationParts.joinToString(", ")
                } else {
                    "Location not set"
                }

                _uiState.value = _uiState.value.copy(
                    fullName = user.fullName.ifBlank { "User" },
                    email = user.email.ifBlank { "No email provided" },
                    phone = user.phone.ifBlank { "No phone number" },
                    location = location,
                    profileImageUrl = user.profilePicture
                )
            }
        }

        viewModelScope.launch {
            savedCompaniesRepository.savedCompanyIds.collect { savedSet ->
                _uiState.value = _uiState.value.copy(
                    favoriteCompaniesCount = savedSet.size
                )
            }
        }
    }

    fun logout() {
        userSession.clear()
    }
}
