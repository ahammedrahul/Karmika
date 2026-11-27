package com.example.karmika.data.auth.remote.request

data class UserOnboardingRequest(
    val role: String = "user",
    val address: AddressRequest,
    val profilePicture: String? = null
)
