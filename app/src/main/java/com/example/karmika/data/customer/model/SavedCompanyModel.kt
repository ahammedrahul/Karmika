package com.example.karmika.data.customer.model

import com.example.karmika.R

data class SavedCompanyModel(
    val id: String,
    val name: String,
    val description: String = "Cooperative service provider",
    val location: String = "Sector 17, Chandigarh",
    val rating: Double = 4.9,
    val reviewCount: Int = 184,
    val experience: String = "6+ years experience",
    val startingPrice: Int = 299,
    val imageResId: Int = R.drawable.img_company_tools,
    val isVerified: Boolean = true,
    val isFavorite: Boolean = true
)
