package com.example.karmika.feature.customer.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.core.data.session.UserSession
import com.example.karmika.data.customer.model.SavedCompanyModel
import com.example.karmika.data.customer.repository.BookingsRepository
import com.example.karmika.data.customer.repository.PaymentsRepository
import com.example.karmika.data.customer.repository.SavedCompaniesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeStatsUiState(
    val totalBookings: Int = 0,
    val activeNow: Int = 0,
    val savedServices: Int = 0,
    val totalSpent: String = "₹0"
)

data class CustomerHomeUiState(
    val customerName: String = "",
    val recommendedCompanies: List<SavedCompanyModel> = emptyList(),
    val stats: HomeStatsUiState = HomeStatsUiState()
)

@HiltViewModel
class CustomerHomeViewModel @Inject constructor(
    private val userSession: UserSession,
    private val savedCompaniesRepository: SavedCompaniesRepository,
    private val bookingsRepository: BookingsRepository,
    private val paymentsRepository: PaymentsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CustomerHomeUiState())
    val uiState: StateFlow<CustomerHomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userSession.currentUser.collect { user ->
                val firstName = user.fullName
                    .trim()
                    .split(" ")
                    .firstOrNull { it.isNotBlank() }
                    ?: "there"

                _uiState.value = _uiState.value.copy(
                    customerName = firstName
                )
            }
        }

        viewModelScope.launch {
            savedCompaniesRepository.savedCompanyIds.collect {
                _uiState.value = _uiState.value.copy(
                    recommendedCompanies = savedCompaniesRepository.getAllCompanies()
                )
            }
        }

        viewModelScope.launch {
            combine(
                bookingsRepository.bookings,
                savedCompaniesRepository.savedCompanyIds,
                paymentsRepository.payments
            ) { bookings, savedIds, payments ->
                val activeCount = bookings.count {
                    it.status.equals("Pending", ignoreCase = true) ||
                    it.status.equals("Confirmed", ignoreCase = true)
                }
                val spentSum = payments.sumOf { it.amount }

                HomeStatsUiState(
                    totalBookings = bookings.size,
                    activeNow = activeCount,
                    savedServices = savedIds.size,
                    totalSpent = "₹$spentSum"
                )
            }.collect { statsState ->
                _uiState.value = _uiState.value.copy(
                    stats = statsState
                )
            }
        }
    }

    fun toggleFavorite(companyId: String) {
        savedCompaniesRepository.toggleFavorite(companyId)
    }
}
