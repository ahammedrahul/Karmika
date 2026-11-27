package com.example.karmika.data.auth.remote.response

data class UserOnboardingResponseData(
    val onboardingCompleted: Boolean,
    val role: String,
    val user: SignupUser?,
    val profile: OnboardingProfileData? = null
)

data class OnboardingProfileData(
    val id: String?,
    val userId: String?,
    val address: AddressResponse?,
    val profilePictureUrl: String?
)

data class AddressResponse(
    val line1: String?,
    val line2: String?,
    val city: String?,
    val state: String?,
    val postalCode: String?,
    val country: String?
)
