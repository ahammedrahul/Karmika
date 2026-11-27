package com.example.karmika.feature.customer.booking

import androidx.lifecycle.ViewModel
import com.example.karmika.core.data.session.UserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class BookingFormViewModel @Inject constructor(
    userSession: UserSession
) : ViewModel() {
    val currentUser = userSession.currentUser
}
