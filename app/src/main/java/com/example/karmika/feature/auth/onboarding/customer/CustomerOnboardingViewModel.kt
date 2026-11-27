package com.example.karmika.feature.auth.onboarding.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.core.data.network.KarmikaApi
import com.example.karmika.core.data.session.UserSession
import com.example.karmika.data.auth.remote.request.AddressRequest
import com.example.karmika.data.auth.remote.request.UserOnboardingRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class CustomerOnboardingViewModel @Inject constructor(
    private val karmikaApi: KarmikaApi,
    private val userSession: UserSession
) : ViewModel() {

    private val _uiState = MutableStateFlow(CustomerOnboardingUiState())
    val uiState: StateFlow<CustomerOnboardingUiState> = _uiState.asStateFlow()

    fun onStreetAddressChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            streetAddress = value,
            streetAddressError = null,
            errorMessage = null
        )
    }

    fun onApartmentChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            apartment = value,
            errorMessage = null
        )
    }

    fun onCityChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            city = value,
            cityError = null,
            errorMessage = null
        )
    }

    fun onStateChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            state = value,
            stateError = null,
            errorMessage = null
        )
    }

    fun onPostalCodeChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            postalCode = value,
            postalCodeError = null,
            errorMessage = null
        )
    }

    fun onCountryChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            country = value,
            errorMessage = null
        )
    }

    fun validateAndSubmit(onSuccess: () -> Unit) {
        if (!validateAddress()) return

        val currentState = _uiState.value
        val profilePicture = userSession.currentUser.value.profilePicture

        val request = UserOnboardingRequest(
            role = "user",
            address = AddressRequest(
                line1 = currentState.streetAddress.trim(),
                line2 = currentState.apartment.trim().ifBlank { null },
                city = currentState.city.trim(),
                state = currentState.state.trim(),
                postalCode = currentState.postalCode.trim(),
                country = currentState.country.trim().ifBlank { "India" }
            ),
            profilePicture = profilePicture
        )

        viewModelScope.launch {
            _uiState.value = currentState.copy(
                isSubmitting = true,
                errorMessage = null
            )

            try {
                val response = karmikaApi.submitUserOnboarding(request)

                if (!response.success || response.data == null) {
                    _uiState.value = _uiState.value.copy(
                        isSubmitting = false,
                        errorMessage = response.message ?: "Onboarding failed. Please try again."
                    )
                    return@launch
                }

                userSession.updateUser(
                    role = "user",
                    onboardingCompleted = true,
                    city = currentState.city.trim(),
                    state = currentState.state.trim()
                )

                _uiState.value = _uiState.value.copy(
                    isSubmitting = false,
                    onboardingSuccess = true
                )

                onSuccess()

            } catch (e: HttpException) {
                val errorMsg = when (e.code()) {
                    401 -> "Unauthorized. Please log in again."
                    403 -> "Access forbidden."
                    409 -> "User has already completed onboarding."
                    else -> "Failed to submit onboarding details (${e.code()})."
                }
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false,
                    errorMessage = errorMsg
                )
            } catch (e: IOException) {
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false,
                    errorMessage = "Network error. Please check your connection."
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false,
                    errorMessage = e.message ?: "An unexpected error occurred."
                )
            }
        }
    }

    fun validateAddress(): Boolean {
        val currentState = _uiState.value

        var streetAddressError: String? = null
        var cityError: String? = null
        var stateError: String? = null
        var postalCodeError: String? = null

        if (currentState.streetAddress.isBlank()) {
            streetAddressError = "Street address is required"
        }

        if (currentState.city.isBlank()) {
            cityError = "City is required"
        }

        if (currentState.state.isBlank()) {
            stateError = "State / Region is required"
        }

        if (currentState.postalCode.isBlank()) {
            postalCodeError = "Postal / PIN code is required"
        } else if (!currentState.postalCode.all { it.isDigit() }) {
            postalCodeError = "Enter a valid PIN code"
        }

        _uiState.value = currentState.copy(
            streetAddressError = streetAddressError,
            cityError = cityError,
            stateError = stateError,
            postalCodeError = postalCodeError
        )

        return streetAddressError == null &&
                cityError == null &&
                stateError == null &&
                postalCodeError == null
    }
}
