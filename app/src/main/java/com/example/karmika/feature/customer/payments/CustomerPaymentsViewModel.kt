package com.example.karmika.feature.customer.payments

import androidx.lifecycle.ViewModel
import com.example.karmika.core.data.session.CurrentUserData
import com.example.karmika.core.data.session.UserSession
import com.example.karmika.data.customer.repository.PaymentsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class CustomerPaymentsViewModel @Inject constructor(
    private val paymentsRepository: PaymentsRepository,
    private val userSession: UserSession
) : ViewModel() {

    val payments: StateFlow<List<PaymentItemUiModel>> = paymentsRepository.payments
    val currentUser: StateFlow<CurrentUserData> = userSession.currentUser

    fun addPayment(
        serviceName: String,
        providerName: String,
        bookingId: String,
        transactionId: String,
        paymentMode: String,
        date: String,
        time: String,
        amount: Int,
        status: String = "Successful",
        scheduledDate: String = date,
        scheduledTime: String = time
    ) {
        paymentsRepository.addPayment(
            serviceName = serviceName,
            providerName = providerName,
            bookingId = bookingId,
            transactionId = transactionId,
            paymentMode = paymentMode,
            date = date,
            time = time,
            amount = amount,
            status = status,
            scheduledDate = scheduledDate,
            scheduledTime = scheduledTime
        )
    }
}
