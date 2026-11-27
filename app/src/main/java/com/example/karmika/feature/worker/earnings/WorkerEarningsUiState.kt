package com.example.karmika.feature.worker.earnings

data class WorkerEarningsUiState(
    val totalEarnings: String = "₹0",
    val monthlyEarningsChange: String = "₹0",
    val pendingAmount: String = "₹399",
    val completedJobsCount: Int = 0,
    val withdrawnAmount: String = "₹0",
    val availableForWithdrawal: String = "₹0",
    val selectedPeriod: String = "This Month",
    val transactions: List<TransactionItem> = emptyList(),
    val isLoading: Boolean = false
)

data class TransactionItem(
    val id: String,
    val date: String,
    val type: String,
    val description: String,
    val amount: String,
    val status: String
)
