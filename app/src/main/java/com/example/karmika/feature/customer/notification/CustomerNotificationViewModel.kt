package com.example.karmika.feature.customer.notification

import androidx.lifecycle.ViewModel
import com.example.karmika.data.customer.repository.NotificationsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class CustomerNotificationViewModel @Inject constructor(
    private val notificationsRepository: NotificationsRepository
) : ViewModel() {

    val notifications: StateFlow<List<CustomerNotification>> = notificationsRepository.notifications

    fun markAllAsRead() {
        notificationsRepository.markAllAsRead()
    }

    fun deleteNotification(id: String) {
        notificationsRepository.deleteNotification(id)
    }
}
