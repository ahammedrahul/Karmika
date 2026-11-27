package com.example.karmika.data.customer.repository

import com.example.karmika.feature.customer.payments.PaymentItemUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PaymentsRepository @Inject constructor() {

    private val _payments = MutableStateFlow(
        listOf(
            PaymentItemUiModel(
                id = "pay_1",
                serviceName = "Deep Home Cleaning & Disinfection",
                providerName = "Apex Cooperative Services Ltd",
                bookingId = "KMK-182829",
                transactionId = "TXN_ESC_1795304888044_4103",
                paymentMode = "UPI",
                date = "22 Nov 2026",
                time = "04:16 AM",
                amount = 999,
                status = "Processing",
                scheduledDate = "22 Nov 2026",
                scheduledTime = "04:16 AM"
            ),
            PaymentItemUiModel(
                id = "pay_2",
                serviceName = "Residential Electrical Repair & Wiring",
                providerName = "Apex Cooperative Services Ltd",
                bookingId = "KMK-182830",
                transactionId = "TXN_ESC_1795304888055_4104",
                paymentMode = "Credit Card",
                date = "21 Nov 2026",
                time = "10:00 AM",
                amount = 299,
                status = "Processing",
                scheduledDate = "21 Nov 2026",
                scheduledTime = "10:00 AM"
            )
        )
    )
    val payments: StateFlow<List<PaymentItemUiModel>> = _payments.asStateFlow()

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
        val newPayment = PaymentItemUiModel(
            id = "pay_${System.currentTimeMillis()}",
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
        _payments.update { listOf(newPayment) + it }
    }
}
