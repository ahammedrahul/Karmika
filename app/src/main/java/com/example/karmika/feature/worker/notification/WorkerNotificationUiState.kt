package com.example.karmika.feature.worker.notification

enum class WorkerNotificationType {
    JOB_ASSIGNED, PAYMENT, REMINDER, SYSTEM
}

data class WorkerNotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val time: String,
    val type: WorkerNotificationType,
    val isRead: Boolean = false
)

data class WorkerNotificationUiState(
    val notifications: List<WorkerNotificationItem> = listOf(
        WorkerNotificationItem(
            id = "1",
            title = "New Job Assigned",
            message = "Apex Cooperative Services Ltd assigned you a new wiring & electrical job in Sector 17.",
            time = "10 mins ago",
            type = WorkerNotificationType.JOB_ASSIGNED,
            isRead = false
        ),
        WorkerNotificationItem(
            id = "2",
            title = "Payment Processed",
            message = "Your weekly payout of ₹4,500 has been credited to your bank account.",
            time = "2 hours ago",
            type = WorkerNotificationType.PAYMENT,
            isRead = false
        ),
        WorkerNotificationItem(
            id = "3",
            title = "Profile Verified",
            message = "Your biometric face photo and professional credentials have been verified successfully.",
            time = "Yesterday",
            type = WorkerNotificationType.SYSTEM,
            isRead = true
        )
    ),
    val selectedCategory: String = "All",
    val isLoading: Boolean = false
)
