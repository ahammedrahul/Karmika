package com.example.karmika.feature.auth.onboarding.company

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.karmika.core.ui.designsystem.KarmikaColors
import com.example.karmika.core.ui.designsystem.KarmikaDimensions
import com.example.karmika.feature.auth.onboarding.common.components.OnboardingHeader
import com.example.karmika.feature.auth.onboarding.common.components.OnboardingStepper

@Composable
fun CompanyOnboardingScreen(
    modifier: Modifier = Modifier,
    viewModel: CompanyOnboardingViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
    onComplete: () -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    val context = LocalContext.current

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { error ->
            Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color(0xFFF8FAFC),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .padding(horizontal = KarmikaDimensions.ScreenHorizontalPadding, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Top Header: Same OnboardingHeader used for user/worker
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OnboardingHeader(
                    onBackClick = {
                        if (uiState.currentStep == 3) {
                            viewModel.setStep(2)
                        } else {
                            onBack()
                        }
                    },
                )

                OnboardingStepper(currentStep = uiState.currentStep)
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(KarmikaColors.Border.copy(alpha = 0.6f)),
            )

            // Scrollable Content Form (Vertically Aligned)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                if (uiState.currentStep == 2) {
                    // Profile Step: Company Details
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Company Details",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF0F172A),
                        )
                        Text(
                            text = "Provide your organization details to create your enterprise account.",
                            fontSize = 12.5.sp,
                            color = Color(0xFF64748B),
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    // 1. Organization Name
                    LabeledTextField(
                        label = "Organization Name *",
                        value = uiState.organizationName,
                        onValueChange = viewModel::updateOrganizationName,
                        placeholder = "e.g. Acme Services Co.",
                    )

                    // 2. Business Email
                    LabeledTextField(
                        label = "Business Email *",
                        value = uiState.businessEmail,
                        onValueChange = viewModel::updateBusinessEmail,
                        placeholder = "e.g. contact@acme.com",
                    )

                    // 3. Business Phone
                    LabeledTextField(
                        label = "Business Phone *",
                        value = uiState.businessPhone,
                        onValueChange = viewModel::updateBusinessPhone,
                        placeholder = "e.g. +91 9876543210",
                    )

                    // 4. Organization Type Dropdown
                    OrganizationTypeDropdown(
                        selectedValue = uiState.organizationType,
                        onValueChange = viewModel::updateOrganizationType,
                    )

                    // 5. Representative Name
                    LabeledTextField(
                        label = "Representative Name *",
                        value = uiState.representativeName,
                        onValueChange = viewModel::updateRepresentativeName,
                        placeholder = "e.g. John Doe",
                    )

                    // 6. Representative Designation
                    LabeledTextField(
                        label = "Representative Designation *",
                        value = uiState.representativeDesignation,
                        onValueChange = viewModel::updateRepresentativeDesignation,
                        placeholder = "e.g. Manager",
                    )
                } else {
                    // Address Step (Step 3) matching screenshot
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Your Service Address",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF0F172A),
                        )
                        Text(
                            text = "Where should our verified skilled workers provide service?",
                            fontSize = 12.5.sp,
                            color = Color(0xFF64748B),
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    // Street Address / House No. *
                    LabeledTextField(
                        label = "Street Address / House No. *",
                        value = uiState.streetAddress,
                        onValueChange = viewModel::updateStreetAddress,
                        placeholder = "e.g. House No. 42, Sector 17-A",
                    )

                    // Apartment, Floor, Landmark (Optional)
                    LabeledTextField(
                        label = "Apartment, Floor, Landmark (Optional)",
                        value = uiState.apartment,
                        onValueChange = viewModel::updateApartment,
                        placeholder = "e.g. Near City Garden, 2nd Floor",
                    )

                    // City & State / Region side-by-side
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            LabeledTextField(
                                label = "City *",
                                value = uiState.city,
                                onValueChange = viewModel::updateCity,
                                placeholder = "e.g. Chandigarh",
                            )
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            LabeledTextField(
                                label = "State / Region *",
                                value = uiState.state,
                                onValueChange = viewModel::updateState,
                                placeholder = "e.g. Punjab",
                            )
                        }
                    }

                    // Postal / PIN Code & Country side-by-side
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            LabeledTextField(
                                label = "Postal / PIN Code *",
                                value = uiState.postalCode,
                                onValueChange = viewModel::updatePostalCode,
                                placeholder = "e.g. 160017",
                            )
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            LabeledTextField(
                                label = "Country *",
                                value = uiState.country,
                                onValueChange = viewModel::updateCountry,
                                placeholder = "India",
                            )
                        }
                    }
                }
            }

            // Bottom Action Bar: Back & Continue / Complete Setup
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedButton(
                    onClick = {
                        if (uiState.currentStep == 3) {
                            viewModel.setStep(2)
                        } else {
                            onBack()
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                    modifier = Modifier.height(44.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                        tint = Color(0xFF475569),
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Back",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF475569),
                    )
                }

                Button(
                    onClick = {
                        if (uiState.currentStep == 2) {
                            if (viewModel.validateCurrentStep()) viewModel.setStep(3)
                        } else {
                            viewModel.submitOnboarding(onComplete)
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF059669),
                        contentColor = Color.White,
                    ),
                    enabled = !uiState.isLoading,
                    modifier = Modifier.height(44.dp),
                ) {
                    Text(
                        text = if (uiState.isLoading) "Submitting..." else if (uiState.currentStep == 2) "Continue" else "Complete Setup",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun LabeledTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF334155),
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder,
                    fontSize = 12.5.sp,
                    color = Color(0xFF94A3B8),
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Color(0xFF059669),
                unfocusedBorderColor = Color(0xFFE2E8F0),
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OrganizationTypeDropdown(
    selectedValue: String,
    onValueChange: (String) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val options = listOf("Private Company", "Cooperative", "NGO", "Sole Proprietorship")

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            text = "Organization Type",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF334155),
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth(),
        ) {
            OutlinedTextField(
                value = selectedValue,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color(0xFF059669),
                    unfocusedBorderColor = Color(0xFFE2E8F0),
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true)
                    .height(50.dp),
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color.White),
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(text = option, fontSize = 13.sp, color = Color(0xFF0F172A)) },
                        onClick = {
                            onValueChange(option)
                            expanded = false
                        },
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun CompanyOnboardingScreenPreview() {
    CompanyOnboardingScreen()
}
