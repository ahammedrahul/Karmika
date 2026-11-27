package com.example.karmika.feature.customer.booking

import androidx.lifecycle.ViewModel
import com.example.karmika.data.customer.repository.BookingsRepository
import com.example.karmika.domain.customer.model.Booking
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class CustomerBookingViewModel @Inject constructor(
    private val bookingsRepository: BookingsRepository
) : ViewModel() {

    val bookings: StateFlow<List<Booking>> = bookingsRepository.bookings

    fun markComplete(bookingId: String) {
        bookingsRepository.markBookingComplete(bookingId)
    }

    fun cancelBooking(bookingId: String) {
        bookingsRepository.cancelBooking(bookingId)
    }

    fun addBooking(booking: Booking) {
        bookingsRepository.addBooking(booking)
    }
}
