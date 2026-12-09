package com.example.karmika.data.auth.remote.response

data class CompanyOnboardingResponseData(
    val onboardingCompleted: Boolean,
    val role: String,
    val user: SignupUser? = null,
    val profile: CompanyOnboardingProfile? = null,
)

data class CompanyOnboardingProfile(
    val id: String? = null,
    val userId: String? = null,
    val organizationName: String? = null,
    val organizationType: String? = null,
)
