package com.example.karmika.core.data.session

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

data class CurrentUserData(
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val role: String? = null,
    val token: String? = null,
    val onboardingCompleted: Boolean = false,
    val profilePicture: String? = null,
    val city: String = "",
    val state: String = ""
)

@Singleton
class UserSession @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _currentUser = MutableStateFlow(loadFromPrefs())
    val currentUser: StateFlow<CurrentUserData> = _currentUser.asStateFlow()

    private fun loadFromPrefs(): CurrentUserData {
        return CurrentUserData(
            fullName = prefs.getString(KEY_FULL_NAME, "") ?: "",
            email = prefs.getString(KEY_EMAIL, "") ?: "",
            phone = prefs.getString(KEY_PHONE, "") ?: "",
            role = prefs.getString(KEY_ROLE, null),
            token = prefs.getString(KEY_TOKEN, null),
            onboardingCompleted = prefs.getBoolean(KEY_ONBOARDING_COMPLETED, false),
            profilePicture = prefs.getString(KEY_PROFILE_PICTURE, null),
            city = prefs.getString(KEY_CITY, "") ?: "",
            state = prefs.getString(KEY_STATE, "") ?: ""
        )
    }

    fun updateUser(
        fullName: String? = null,
        email: String? = null,
        phone: String? = null,
        role: String? = null,
        token: String? = null,
        onboardingCompleted: Boolean? = null,
        profilePicture: String? = null,
        city: String? = null,
        state: String? = null
    ) {
        val current = _currentUser.value
        val updated = current.copy(
            fullName = fullName ?: current.fullName,
            email = email ?: current.email,
            phone = phone ?: current.phone,
            role = role ?: current.role,
            token = token ?: current.token,
            onboardingCompleted = onboardingCompleted ?: current.onboardingCompleted,
            profilePicture = profilePicture ?: current.profilePicture,
            city = city ?: current.city,
            state = state ?: current.state
        )
        _currentUser.value = updated

        prefs.edit().apply {
            putString(KEY_FULL_NAME, updated.fullName)
            putString(KEY_EMAIL, updated.email)
            putString(KEY_PHONE, updated.phone)
            putString(KEY_ROLE, updated.role)
            putString(KEY_TOKEN, updated.token)
            putBoolean(KEY_ONBOARDING_COMPLETED, updated.onboardingCompleted)
            putString(KEY_PROFILE_PICTURE, updated.profilePicture)
            putString(KEY_CITY, updated.city)
            putString(KEY_STATE, updated.state)
        }.apply()
    }

    fun markOnboardingCompleted() {
        updateUser(onboardingCompleted = true)
    }

    fun clear() {
        _currentUser.value = CurrentUserData()
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREFS_NAME = "karmika_user_session"
        private const val KEY_FULL_NAME = "full_name"
        private const val KEY_EMAIL = "email"
        private const val KEY_PHONE = "phone"
        private const val KEY_ROLE = "role"
        private const val KEY_TOKEN = "token"
        private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        private const val KEY_PROFILE_PICTURE = "profile_picture"
        private const val KEY_CITY = "city"
        private const val KEY_STATE = "state"
    }
}
