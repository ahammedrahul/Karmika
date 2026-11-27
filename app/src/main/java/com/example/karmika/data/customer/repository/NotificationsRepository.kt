package com.example.karmika.data.customer.repository

import com.example.karmika.feature.customer.notification.CustomerNotification
import com.example.karmika.feature.customer.notification.NotificationType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationsRepository @Inject constructor() {

    private val _notifications = MutableStateFlow(
        listOf(
            CustomerNotification(
                id = "1",
                title = "Booking Confirmed",
                message = "Your plumbing service has been confirmed for tomorrow.",
                time = "10 min ago",
                type = NotificationType.BOOKING,
                isRead = false
            ),
            CustomerNotification(
                id = "2",
                title = "Service Reminder",
                message = "Your home cleaning service is scheduled for tomorrow at 10:00 AM.",
                time = "2 hours ago",
                type = NotificationType.REMINDER,
                isRead = false
            ),
            CustomerNotification(
                id = "3",
                title = "Booking Completed",
                message = "Your electrical maintenance service has been completed successfully.",
                time = "Yesterday",
                type = NotificationType.SUCCESS,
                isRead = true
            ),
            CustomerNotification(
                id = "4",
                title = "Booking Cancelled",
                message = "Your pest control service booking was cancelled as requested.",
                time = "2 days ago",
                type = NotificationType.CANCELLED,
                isRead = true
            )
        )
    )
    val notifications: StateFlow<List<CustomerNotification>> = _notifications.asStateFlow()

    fun markAllAsRead() {
        _notifications.update { list ->
            list.map { it.copy(isRead = true) }
        }
    }

    fun deleteNotification(id: String) {
        _notifications.update { list ->
            list.filterNot { it.id == id }
        }
    }
}
