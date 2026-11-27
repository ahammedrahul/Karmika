package com.example.karmika.data.customer.repository

import com.example.karmika.domain.customer.model.Booking
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookingsRepository @Inject constructor() {

    private val _bookings = MutableStateFlow(
        listOf(
            Booking(
                bookingId = "BK1001",
                companyName = "Karmika Home Services",
                serviceName = "AC Repair & Servicing",
                bookingDate = "15 September 2026",
                bookingTime = "08:30 AM",
                arrivalDate = "20 September 2026",
                arrivalTime = "10:00 AM - 12:00 PM",
                status = "Confirmed",
                totalAmount = 850.00
            ),
            Booking(
                bookingId = "BK1002",
                companyName = "Reliable Electricians",
                serviceName = "Electrical Wiring & Setup",
                bookingDate = "15 September 2026",
                bookingTime = "09:30 AM",
                arrivalDate = "22 September 2026",
                arrivalTime = "02:00 PM - 04:00 PM",
                status = "Pending",
                totalAmount = 1200.00
            ),
            Booking(
                bookingId = "BK1003",
                companyName = "Clean Home Services",
                serviceName = "Deep House Cleaning",
                bookingDate = "10 September 2026",
                bookingTime = "10:00 AM",
                arrivalDate = "12 September 2026",
                arrivalTime = "11:00 AM - 01:00 PM",
                status = "Completed",
                totalAmount = 700.00
            ),
            Booking(
                bookingId = "BK1004",
                companyName = "Karmika Plumbing",
                serviceName = "Pipe Repair & Leakage",
                bookingDate = "8 September 2026",
                bookingTime = "02:00 PM",
                arrivalDate = "9 September 2026",
                arrivalTime = "03:00 PM - 05:00 PM",
                status = "Cancelled",
                totalAmount = 500.00
            )
        )
    )
    val bookings: StateFlow<List<Booking>> = _bookings.asStateFlow()

    fun markBookingComplete(bookingId: String) {
        _bookings.update { list ->
            list.map { booking ->
                if (booking.bookingId.equals(bookingId, ignoreCase = true)) {
                    booking.copy(status = "Completed")
                } else {
                    booking
                }
            }
        }
    }

    fun cancelBooking(bookingId: String) {
        _bookings.update { list ->
            list.map { booking ->
                if (booking.bookingId.equals(bookingId, ignoreCase = true)) {
                    booking.copy(status = "Cancelled")
                } else {
                    booking
                }
            }
        }
    }

    fun addBooking(booking: Booking) {
        _bookings.update { listOf(booking) + it }
    }
}
