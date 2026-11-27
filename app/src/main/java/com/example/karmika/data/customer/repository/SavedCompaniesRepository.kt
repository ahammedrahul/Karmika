package com.example.karmika.data.customer.repository

import android.content.Context
import com.example.karmika.R
import com.example.karmika.data.customer.model.SavedCompanyModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SavedCompaniesRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    val defaultCompanies = listOf(
        SavedCompanyModel(
            id = "comp_1",
            name = "Karmika Home Experts",
            description = "Cooperative service provider",
            location = "Sector 17, Chandigarh",
            rating = 4.9,
            reviewCount = 184,
            experience = "6+ years experience",
            startingPrice = 299,
            imageResId = R.drawable.img_company_tools,
            isVerified = true
        ),
        SavedCompanyModel(
            id = "comp_2",
            name = "Reliable Service Solutions",
            description = "Professional maintenance & repair",
            location = "Industrial Area, Phase 1",
            rating = 4.7,
            reviewCount = 95,
            experience = "4+ years experience",
            startingPrice = 349,
            imageResId = R.drawable.img_company_tools,
            isVerified = true
        ),
        SavedCompanyModel(
            id = "comp_3",
            name = "QuickFix Professionals",
            description = "On-demand home technician services",
            location = "Sector 22, Chandigarh",
            rating = 4.6,
            reviewCount = 110,
            experience = "5+ years experience",
            startingPrice = 399,
            imageResId = R.drawable.img_company_tools,
            isVerified = true
        ),
        SavedCompanyModel(
            id = "comp_4",
            name = "Apex Tech & Home Services",
            description = "Certified electronics & appliance team",
            location = "Sector 35, Chandigarh",
            rating = 4.8,
            reviewCount = 142,
            experience = "7+ years experience",
            startingPrice = 279,
            imageResId = R.drawable.img_company_tools,
            isVerified = true
        )
    )

    private val _savedCompanyIds = MutableStateFlow(loadSavedIds())
    val savedCompanyIds: StateFlow<Set<String>> = _savedCompanyIds.asStateFlow()

    private fun loadSavedIds(): Set<String> {
        val savedSet = prefs.getStringSet(KEY_SAVED_IDS, null)
        return savedSet ?: setOf("comp_1")
    }

    fun isFavorite(companyId: String): Boolean {
        return _savedCompanyIds.value.contains(companyId)
    }

    fun toggleFavorite(companyId: String) {
        val current = _savedCompanyIds.value.toMutableSet()
        if (current.contains(companyId)) {
            current.remove(companyId)
        } else {
            current.add(companyId)
        }
        _savedCompanyIds.value = current
        prefs.edit().putStringSet(KEY_SAVED_IDS, current).apply()
    }

    fun getSavedCompanies(): List<SavedCompanyModel> {
        val savedIds = _savedCompanyIds.value
        return defaultCompanies.filter { savedIds.contains(it.id) }.map { it.copy(isFavorite = true) }
    }

    fun getAllCompanies(): List<SavedCompanyModel> {
        val savedIds = _savedCompanyIds.value
        return defaultCompanies.map { it.copy(isFavorite = savedIds.contains(it.id)) }
    }

    companion object {
        private const val PREFS_NAME = "karmika_saved_companies"
        private const val KEY_SAVED_IDS = "saved_company_ids"
    }
}
