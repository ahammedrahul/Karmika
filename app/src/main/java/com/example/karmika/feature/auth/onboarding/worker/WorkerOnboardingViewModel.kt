package com.example.karmika.feature.auth.onboarding.worker

import android.net.Uri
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
class WorkerOnboardingViewModel @Inject constructor(
    private val userSession: UserSession
) : ViewModel() {

    private val _uiState = MutableStateFlow(WorkerOnboardingUiState())
    val uiState: StateFlow<WorkerOnboardingUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userSession.currentUser.collect { user ->
                _uiState.value = _uiState.value.copy(
                    fullName = user.fullName.ifBlank { "Worker" },
                    email = user.email.ifBlank { "worker54@gmail.com" },
                    phone = user.phone.ifBlank { "8974574585" },
                    city = user.city.ifBlank { "Chandigarh" },
                    state = user.state.ifBlank { "Punjab" }
                )
            }
        }
    }

    fun onImageUrlChanged(value: String) {
        _uiState.value = _uiState.value.copy(profileImageUrl = value)
    }

    fun onProfessionChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            profession = value,
            professionError = null,
            errorMessage = null
        )
    }

    fun onDateOfBirthChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            dateOfBirth = value,
            dateOfBirthError = null,
            errorMessage = null
        )
    }

    fun onGenderChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            gender = value,
            errorMessage = null
        )
    }

    fun onExperienceChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            experienceYears = value,
            experienceError = null,
            errorMessage = null
        )
    }

    fun onServiceRadiusChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            serviceRadiusKm = value,
            errorMessage = null
        )
    }

    fun onBioChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            bio = value,
            bioError = null,
            errorMessage = null
        )
    }

    fun onHouseFlatChanged(value: String) {
        _uiState.value = _uiState.value.copy(houseFlat = value)
    }

    fun onStreetAddressChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            streetAddress = value,
            streetAddressError = null,
            errorMessage = null
        )
    }

    fun onLandmarkChanged(value: String) {
        _uiState.value = _uiState.value.copy(landmark = value)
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

    fun onPhotoSelected(uri: Uri) {
        _uiState.value = _uiState.value.copy(profilePhotoUri = uri)
    }

    fun onAvatarSelected(index: Int) {
        _uiState.value = _uiState.value.copy(selectedAvatar = index)
    }

    fun validateStep2AndProceed(): Boolean {
        val currentState = _uiState.value

        var professionError: String? = null
        var dateOfBirthError: String? = null
        var experienceError: String? = null
        var bioError: String? = null

        if (currentState.profession.isBlank()) {
            professionError = "Profession is required"
        }
        if (currentState.dateOfBirth.isBlank()) {
            dateOfBirthError = "Date of birth is required"
        }
        if (currentState.experienceYears.isBlank()) {
            experienceError = "Years of experience is required"
        }
        if (currentState.bio.isBlank()) {
            bioError = "Professional bio is required"
        }

        if (professionError != null || dateOfBirthError != null || experienceError != null || bioError != null) {
            _uiState.value = currentState.copy(
                professionError = professionError,
                dateOfBirthError = dateOfBirthError,
                experienceError = experienceError,
                bioError = bioError,
                errorMessage = "Please fill in all required professional details"
            )
            return false
        }

        _uiState.value = currentState.copy(
            currentStep = 3,
            errorMessage = null
        )
        return true
    }

    fun goToPreviousStep() {
        if (_uiState.value.currentStep > 2) {
            _uiState.value = _uiState.value.copy(
                currentStep = 2,
                errorMessage = null
            )
        }
    }

    fun validateAndSubmit(onSuccess: () -> Unit) {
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
            stateError = "State is required"
        }
        if (currentState.postalCode.isBlank()) {
            postalCodeError = "Postal/PIN code is required"
        }

        if (streetAddressError != null || cityError != null || stateError != null || postalCodeError != null) {
            _uiState.value = currentState.copy(
                streetAddressError = streetAddressError,
                cityError = cityError,
                stateError = stateError,
                postalCodeError = postalCodeError,
                errorMessage = "Please fill in all required work and service address details"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = currentState.copy(
                isSubmitting = true,
                errorMessage = null
            )

            userSession.updateUser(
                role = "worker",
                onboardingCompleted = true,
                city = currentState.city.trim(),
                state = currentState.state.trim(),
                profilePicture = currentState.profilePhotoUri?.toString()
            )

            _uiState.value = _uiState.value.copy(
                isSubmitting = false,
                onboardingSuccess = true
            )

            onSuccess()
        }
    }
}
