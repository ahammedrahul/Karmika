package com.example.karmika.feature.company.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.karmika.feature.company.profile.components.AboutCompanyCard
import com.example.karmika.feature.company.profile.components.CompanyGeneralCard
import com.example.karmika.feature.company.profile.components.CompanyNotificationsCard
import com.example.karmika.feature.company.profile.components.CompanyPreferencesCard
import com.example.karmika.feature.company.profile.components.CompanyPrivacyCard
import com.example.karmika.feature.company.profile.components.CompanyProfileCard

@Composable
fun CompanyProfileScreen(
    modifier: Modifier = Modifier,
    onEditAboutClick: () -> Unit = {},
    onGeneralClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {},
    onPreferencesClick: () -> Unit = {},
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { CompanyProfileCard() }
        item { AboutCompanyCard(onEditClick = onEditAboutClick) }
        item { CompanyGeneralCard(onBusinessDetailsClick = onGeneralClick) }
        item { CompanyNotificationsCard(onNotificationSettingsClick = onNotificationsClick) }
        item { CompanyPrivacyCard(onSecuritySettingsClick = onPrivacyClick) }
        item { CompanyPreferencesCard(onLanguageClick = onPreferencesClick) }
    }
}
