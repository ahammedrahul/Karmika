package com.example.karmika.feature.worker.profile

data class WorkerProfileUiState(
    val fullName: String = "Rahul Ahammed",
    val role: String = "Worker",
    val rating: Double = 4.8,
    val reviewCount: Int = 128,
    val jobsDone: Int = 48,
    val totalEarnings: String = "₹24,800",
    val onTimePercentage: Int = 98,
    val profileCompletion: Int = 80,
    val isVerified: Boolean = true
)
