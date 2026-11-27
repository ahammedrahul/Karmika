package com.example.karmika.feature.auth.onboarding.worker

import android.net.Uri

data class WorkerOnboardingUiState(
    // Step navigation (2 = Profile, 3 = Address)
    val currentStep: Int = 2,

    // Profile info
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val profilePhotoUri: Uri? = null,
    val profileImageUrl: String = "",
    val selectedAvatar: Int = 0,

    // Address / Location info
    val houseFlat: String = "",
    val streetAddress: String = "",
    val landmark: String = "",
    val city: String = "Chandigarh",
    val state: String = "Punjab",
    val postalCode: String = "",

    // Professional Details (as in screenshot)
    val profession: String = "",
    val dateOfBirth: String = "",
    val gender: String = "Male",
    val experienceYears: String = "",
    val serviceRadiusKm: String = "10",
    val bio: String = "",

    // Field Errors
    val professionError: String? = null,
    val dateOfBirthError: String? = null,
    val experienceError: String? = null,
    val bioError: String? = null,
    val streetAddressError: String? = null,
    val cityError: String? = null,
    val stateError: String? = null,
    val postalCodeError: String? = null,

    // UI state
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val onboardingSuccess: Boolean = false
)
