package com.example.karmika.feature.auth.onboarding.company

data class CompanyOnboardingUiState(
    val currentStep: Int = 2, // 2 = Profile (Company Details), 3 = Address
    val organizationName: String = "",
    val businessEmail: String = "",
    val businessPhone: String = "",
    val organizationType: String = "Private Company",
    val representativeName: String = "",
    val representativeDesignation: String = "",
    val streetAddress: String = "",
    val apartment: String = "",
    val city: String = "",
    val state: String = "",
    val postalCode: String = "",
    val country: String = "India",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val onboardingSuccess: Boolean = false,
)
