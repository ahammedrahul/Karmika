package com.example.karmika.app.navigation

import androidx.lifecycle.ViewModel
import com.example.karmika.core.data.session.UserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AppNavViewModel @Inject constructor(
    val userSession: UserSession
) : ViewModel()
