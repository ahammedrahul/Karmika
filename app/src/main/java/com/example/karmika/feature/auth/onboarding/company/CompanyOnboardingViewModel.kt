package com.example.karmika.feature.auth.onboarding.company

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.core.data.network.KarmikaApi
import com.example.karmika.core.data.session.UserSession
import com.example.karmika.data.auth.remote.request.AddressRequest
import com.example.karmika.data.auth.remote.request.CompanyLocationRequest
import com.example.karmika.data.auth.remote.request.CompanyOnboardingRequest
import com.example.karmika.data.auth.remote.request.CompanyRepresentativeRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class CompanyOnboardingViewModel @Inject constructor(
    private val karmikaApi: KarmikaApi,
    private val userSession: UserSession,
) : ViewModel() {
    private val _uiState = MutableStateFlow(CompanyOnboardingUiState())
    val uiState: StateFlow<CompanyOnboardingUiState> = _uiState.asStateFlow()

    fun updateOrganizationName(value: String) = update { copy(organizationName = value, errorMessage = null) }
    fun updateBusinessEmail(value: String) = update { copy(businessEmail = value, errorMessage = null) }
    fun updateBusinessPhone(value: String) = update { copy(businessPhone = value, errorMessage = null) }
    fun updateOrganizationType(value: String) = update { copy(organizationType = value, errorMessage = null) }
    fun updateRepresentativeName(value: String) = update { copy(representativeName = value, errorMessage = null) }
    fun updateRepresentativeDesignation(value: String) = update { copy(representativeDesignation = value, errorMessage = null) }
    fun updateStreetAddress(value: String) = update { copy(streetAddress = value, errorMessage = null) }
    fun updateApartment(value: String) = update { copy(apartment = value, errorMessage = null) }
    fun updateCity(value: String) = update { copy(city = value, errorMessage = null) }
    fun updateState(value: String) = update { copy(state = value, errorMessage = null) }
    fun updatePostalCode(value: String) = update { copy(postalCode = value, errorMessage = null) }
    fun updateCountry(value: String) = update { copy(country = value, errorMessage = null) }

    private fun update(transform: CompanyOnboardingUiState.() -> CompanyOnboardingUiState) {
        _uiState.update(transform)
    }

    fun setStep(step: Int) {
        _uiState.update { it.copy(currentStep = step, errorMessage = null) }
    }

    fun validateCurrentStep(): Boolean {
        val state = _uiState.value
        val valid = if (state.currentStep == 2) {
            state.organizationName.trim().length >= 2 && state.businessEmail.contains('@') &&
                state.businessPhone.count(Char::isDigit) >= 7 && state.organizationType.isNotBlank() &&
                state.representativeName.isNotBlank() && state.representativeDesignation.isNotBlank()
        } else {
            state.streetAddress.isNotBlank() && state.city.isNotBlank() && state.state.isNotBlank() &&
                state.postalCode.isNotBlank() && state.country.isNotBlank()
        }
        if (!valid) _uiState.update { it.copy(errorMessage = if (state.currentStep == 2)
            "Complete all required company details with a valid email and phone number."
        else "Complete all required address fields.") }
        return valid
    }

    fun submitOnboarding(onSuccess: () -> Unit) {
        if (!validateCurrentStep()) return
        val state = _uiState.value
        val request = CompanyOnboardingRequest(
            organizationName = state.organizationName.trim(),
            organizationType = state.organizationType.trim().lowercase().replace(' ', '_'),
            businessEmail = state.businessEmail.trim(),
            businessPhone = state.businessPhone.trim(),
            locations = listOf(CompanyLocationRequest(
                label = "Head Office",
                address = AddressRequest(
                    line1 = state.streetAddress.trim(),
                    line2 = state.apartment.trim().ifBlank { null },
                    city = state.city.trim(),
                    state = state.state.trim(),
                    postalCode = state.postalCode.trim(),
                    country = state.country.trim(),
                ),
            )),
            representative = CompanyRepresentativeRequest(
                name = state.representativeName.trim(),
                designation = state.representativeDesignation.trim(),
                phone = state.businessPhone.trim(),
                email = state.businessEmail.trim(),
            ),
        )
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val response = karmikaApi.submitCompanyOnboarding(request)
                if (!response.success || response.data == null) {
                    _uiState.update { it.copy(isLoading = false, errorMessage = response.message ?: "Onboarding failed. Please try again.") }
                    return@launch
                }
                userSession.updateUser(role = "company", onboardingCompleted = true, city = state.city.trim(), state = state.state.trim())
                _uiState.update { it.copy(isLoading = false, onboardingSuccess = true) }
                onSuccess()
            } catch (e: HttpException) {
                val message = when (e.code()) {
                    401 -> "Unauthorized. Please log in again."
                    403 -> "Access forbidden."
                    409 -> "Company onboarding has already been completed."
                    else -> "Failed to submit onboarding details (${e.code()})."
                }
                _uiState.update { it.copy(isLoading = false, errorMessage = message) }
            } catch (e: IOException) {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Network error. Please check your connection.") }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, errorMessage = e.message ?: "An unexpected error occurred.") }
            }
        }
    }
}
