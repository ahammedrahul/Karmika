package com.example.karmika.feature.customer.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karmika.data.customer.model.SavedCompanyModel
import com.example.karmika.data.customer.repository.SavedCompaniesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SavedCompaniesUiState(
    val savedCompanies: List<SavedCompanyModel> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class SavedCompaniesViewModel @Inject constructor(
    private val savedCompaniesRepository: SavedCompaniesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SavedCompaniesUiState())
    val uiState: StateFlow<SavedCompaniesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            savedCompaniesRepository.savedCompanyIds.collect {
                _uiState.value = _uiState.value.copy(
                    savedCompanies = savedCompaniesRepository.getSavedCompanies()
                )
            }
        }
    }

    fun toggleFavorite(companyId: String) {
        savedCompaniesRepository.toggleFavorite(companyId)
    }
}
