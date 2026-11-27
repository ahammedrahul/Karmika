package com.example.karmika.data.auth.remote.request

data class AddressRequest(
    val line1: String,
    val line2: String?,
    val city: String,
    val state: String,
    val postalCode: String,
    val country: String
)
