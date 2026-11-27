package com.example.karmika.feature.worker.home

data class WorkerHomeUiState(
    val assignedJobsCount: Int = 1,
    val pendingJobsCount: Int = 0,
    val ongoingJobsCount: Int = 0,
    val availableJobsCount: Int = 16,
    val availableToWithdraw: String = "₹0",
    val earnedThisMonth: String = "₹0",
    val averageRating: Double = 0.0,
    val reviewCount: Int = 0,
    val isLoading: Boolean = false
)
