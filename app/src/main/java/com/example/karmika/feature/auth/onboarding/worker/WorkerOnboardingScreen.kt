package com.example.karmika.feature.auth.onboarding.worker

import android.Manifest
import android.app.DatePickerDialog
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.FlashOn
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationCity
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.PinDrop
import androidx.compose.material.icons.outlined.Upload
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.karmika.core.ui.designsystem.KarmikaColors
import com.example.karmika.core.ui.designsystem.KarmikaDimensions
import com.example.karmika.feature.auth.onboarding.common.components.OnboardingHeader
import com.example.karmika.feature.auth.onboarding.common.components.OnboardingStepper
import java.io.File
import java.util.Calendar
import java.util.Locale

data class ColorThemeOption(
    val id: Int,
    val icon: ImageVector,
    val backgroundBrush: Brush,
    val iconTint: Color
)

private val ColorThemeOptions = listOf(
    ColorThemeOption(
        id = 0,
        icon = Icons.Outlined.Eco,
        backgroundBrush = Brush.linearGradient(listOf(Color(0xFF006B4F), Color(0xFF00966D))),
        iconTint = Color(0xFFE8F6F1)
    ),
    ColorThemeOption(
        id = 1,
        icon = Icons.Outlined.WaterDrop,
        backgroundBrush = Brush.linearGradient(listOf(Color(0xFF2979FF), Color(0xFF64B5F6))),
        iconTint = Color.White
    ),
    ColorThemeOption(
        id = 2,
        icon = Icons.Outlined.FlashOn,
        backgroundBrush = Brush.linearGradient(listOf(Color(0xFFFF8F00), Color(0xFFFFB300))),
        iconTint = Color.White
    ),
    ColorThemeOption(
        id = 3,
        icon = Icons.Outlined.Check,
        backgroundBrush = Brush.linearGradient(listOf(Color(0xFF7B1FA2), Color(0xFFAB47BC))),
        iconTint = Color.White
    )
)

private fun Modifier.dashedBorder(
    strokeWidth: Dp,
    color: Color,
    cornerRadius: Dp
) = this.drawWithContent {
    drawContent()
    val stroke = Stroke(
        width = strokeWidth.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
    )
    drawRoundRect(
        color = color,
        style = stroke,
        cornerRadius = CornerRadius(cornerRadius.toPx())
    )
}

@Composable
fun WorkerOnboardingScreen(
    viewModel: WorkerOnboardingViewModel,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    var isGenderDropdownExpanded by remember { mutableStateOf(false) }

    // URI holder for camera capture temp file
    val cameraImageUri = remember { mutableStateOf<Uri?>(null) }

    // Gallery picker launcher
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.onPhotoSelected(uri)
        }
    }

    // Camera capture launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success: Boolean ->
        if (success) {
            cameraImageUri.value?.let { viewModel.onPhotoSelected(it) }
        }
    }

    // Camera permission launcher
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            val uri = createCameraImageUri(context)
            cameraImageUri.value = uri
            cameraLauncher.launch(uri)
        } else {
            Toast.makeText(context, "Camera permission is required to take a live selfie.", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { err ->
            Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
        ) {
            // Top Header & Stepper Progress Bar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = KarmikaDimensions.ScreenHorizontalPadding,
                        vertical = 4.dp
                    )
            ) {
                OnboardingHeader(
                    onBackClick = {
                        if (uiState.currentStep > 2) {
                            viewModel.goToPreviousStep()
                        } else {
                            onBack()
                        }
                    }
                )

                Spacer(modifier = Modifier.height(4.dp))

                OnboardingStepper(currentStep = uiState.currentStep)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Color(0xFFE2E8F0))
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Scrollable Content depending on currentStep
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
                    .imePadding()
                    .padding(horizontal = KarmikaDimensions.ScreenHorizontalPadding)
                    .verticalScroll(scrollState)
            ) {
                if (uiState.currentStep == 2) {
                    // =====================================================
                    // STEP 2: PROFILE INTERFACE
                    // =====================================================
                    Text(
                        text = "Worker Profile Details",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Provide your professional details to set up your worker account.",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xFF64748B)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 1. WORKER SUMMARY CARD
                    val activeTheme = ColorThemeOptions.getOrElse(uiState.selectedAvatar) {
                        ColorThemeOptions.first()
                    }

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shadowElevation = 0.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(activeTheme.backgroundBrush),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = uiState.fullName.firstOrNull()?.uppercase() ?: "W",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = uiState.fullName.ifBlank { "Worker" },
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0F172A),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(Color(0xFFFEF3C7))
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "Pending Setup",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFFD97706)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Outlined.Email,
                                        contentDescription = null,
                                        modifier = Modifier.size(13.dp),
                                        tint = Color(0xFF64748B)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = uiState.email.ifBlank { "worker54@gmail.com" },
                                        fontSize = 12.sp,
                                        color = Color(0xFF64748B),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Spacer(modifier = Modifier.height(3.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Outlined.CreditCard,
                                        contentDescription = null,
                                        modifier = Modifier.size(13.dp),
                                        tint = Color(0xFF64748B)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = uiState.phone.ifBlank { "8974574585" },
                                        fontSize = 12.sp,
                                        color = Color(0xFF64748B)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // 2. SPECIALIST FACE PHOTO SECTION
                    RequiredLabel(label = "Specialist Face Photo (Mandatory for Biometric Verification)")

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Your face photo will be converted into a secure 128-D mathematical vector embedding to verify your arrival at client locations.",
                        fontSize = 12.sp,
                        color = Color(0xFF64748B),
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(42.dp)
                                .dashedBorder(
                                    strokeWidth = 1.dp,
                                    color = Color(0xFF10B981),
                                    cornerRadius = 8.dp
                                )
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFF0FDF4))
                                .clickable { photoPickerLauncher.launch("image/*") },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Outlined.Upload,
                                    contentDescription = "Upload",
                                    tint = Color(0xFF059669),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (uiState.profilePhotoUri != null || uiState.profileImageUrl.isNotBlank()) "Photo Selected ✓" else "Upload Photo File",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF059669)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(42.dp)
                                .dashedBorder(
                                    strokeWidth = 1.dp,
                                    color = Color(0xFF10B981),
                                    cornerRadius = 8.dp
                                )
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFF0FDF4))
                                .clickable {
                                    val permissionCheck = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                                    if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                                        val uri = createCameraImageUri(context)
                                        cameraImageUri.value = uri
                                        cameraLauncher.launch(uri)
                                    } else {
                                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Outlined.CameraAlt,
                                    contentDescription = "Take Selfie",
                                    tint = Color(0xFF059669),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Take Live Selfie",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF059669)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Supports JPG, PNG, WEBP — facial vector extracted automatically on client and verified in backend.",
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // 3. CHOOSE COLOR THEME
                    Text(
                        text = "Or Choose Color Theme",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF334155)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        ColorThemeOptions.forEach { theme ->
                            val isSelected = uiState.selectedAvatar == theme.id

                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(theme.backgroundBrush)
                                    .border(
                                        width = if (isSelected) 2.5.dp else 0.dp,
                                        color = if (isSelected) Color(0xFF059669) else Color.Transparent,
                                        shape = CircleShape
                                    )
                                    .clickable {
                                        viewModel.onAvatarSelected(theme.id)
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = theme.icon,
                                    contentDescription = null,
                                    tint = theme.iconTint,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // 4. ENTER IMAGE URL (OPTIONAL)
                    Text(
                        text = "Or Enter Image URL (Optional)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF334155)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = uiState.profileImageUrl,
                        onValueChange = viewModel::onImageUrlChanged,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("https://example.com/avatar.jpg", color = Color(0xFF94A3B8), fontSize = 13.sp) },
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Leave empty to use your default colored avatar.",
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(color = Color(0xFFE2E8F0))

                    Spacer(modifier = Modifier.height(20.dp))

                    // 5. PROFESSIONAL DETAILS SECTION
                    Text(
                        text = "Professional Details",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Profession *
                    RequiredLabel(label = "Profession")
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.profession,
                        onValueChange = viewModel::onProfessionChanged,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("e.g. Electrician, Plumber", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        isError = uiState.professionError != null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )
                    uiState.professionError?.let { ErrorText(it) }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Date of Birth *
                    RequiredLabel(label = "Date of Birth")
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.dateOfBirth,
                        onValueChange = viewModel::onDateOfBirthChanged,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val calendar = Calendar.getInstance()
                                DatePickerDialog(
                                    context,
                                    { _, year, month, dayOfMonth ->
                                        val formatted = String.format(Locale.getDefault(), "%02d-%02d-%04d", dayOfMonth, month + 1, year)
                                        viewModel.onDateOfBirthChanged(formatted)
                                    },
                                    calendar.get(Calendar.YEAR) - 25,
                                    calendar.get(Calendar.MONTH),
                                    calendar.get(Calendar.DAY_OF_MONTH)
                                ).show()
                            },
                        placeholder = { Text("dd-mm-yyyy", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        trailingIcon = {
                            IconButton(onClick = {
                                val calendar = Calendar.getInstance()
                                DatePickerDialog(
                                    context,
                                    { _, year, month, dayOfMonth ->
                                        val formatted = String.format(Locale.getDefault(), "%02d-%02d-%04d", dayOfMonth, month + 1, year)
                                        viewModel.onDateOfBirthChanged(formatted)
                                    },
                                    calendar.get(Calendar.YEAR) - 25,
                                    calendar.get(Calendar.MONTH),
                                    calendar.get(Calendar.DAY_OF_MONTH)
                                ).show()
                            }) {
                                Icon(
                                    imageVector = Icons.Default.CalendarToday,
                                    contentDescription = "Select Date",
                                    tint = Color(0xFF475569),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        },
                        isError = uiState.dateOfBirthError != null,
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )
                    uiState.dateOfBirthError?.let { ErrorText(it) }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Gender *
                    RequiredLabel(label = "Gender")
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = uiState.gender,
                            onValueChange = {},
                            readOnly = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { isGenderDropdownExpanded = true },
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowDown,
                                    contentDescription = "Dropdown",
                                    tint = Color(0xFF059669),
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clickable { isGenderDropdownExpanded = true }
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(8.dp),
                            colors = textFieldColors()
                        )

                        DropdownMenu(
                            expanded = isGenderDropdownExpanded,
                            onDismissRequest = { isGenderDropdownExpanded = false },
                            shape = RoundedCornerShape(12.dp),
                            containerColor = Color.White,
                            tonalElevation = 0.dp,
                            shadowElevation = 6.dp,
                            border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                        ) {
                            listOf("Male", "Female", "Other").forEach { option ->
                                val isSelected = uiState.gender.equals(option, ignoreCase = true)
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = option,
                                            fontSize = 14.sp,
                                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                            color = if (isSelected) Color(0xFF059669) else Color(0xFF0F172A)
                                        )
                                    },
                                    onClick = {
                                        viewModel.onGenderChanged(option)
                                        isGenderDropdownExpanded = false
                                    },
                                    modifier = Modifier.background(
                                        if (isSelected) Color(0xFFF0FDF4) else Color.White
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Experience (Years) *
                    RequiredLabel(label = "Experience (Years)")
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.experienceYears,
                        onValueChange = viewModel::onExperienceChanged,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("e.g. 5", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        isError = uiState.experienceError != null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )
                    uiState.experienceError?.let { ErrorText(it) }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Service Radius (km) *
                    RequiredLabel(label = "Service Radius (km)")
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.serviceRadiusKm,
                        onValueChange = viewModel::onServiceRadiusChanged,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("10", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Professional Bio *
                    RequiredLabel(label = "Professional Bio")
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.bio,
                        onValueChange = viewModel::onBioChanged,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp),
                        placeholder = { Text("Tell us about your skills and experience...", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        isError = uiState.bioError != null,
                        singleLine = false,
                        maxLines = 5,
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )
                    uiState.bioError?.let { ErrorText(it) }

                    Spacer(modifier = Modifier.height(24.dp))

                    // ACTION BAR FOR STEP 2 (PROFILE)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onBack,
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFF334155),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Back",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF334155)
                            )
                        }

                        Button(
                            onClick = {
                                viewModel.validateStep2AndProceed()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = KarmikaColors.Primary,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = "Continue",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Continue",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                } else {
                    // =====================================================
                    // STEP 3: ADDRESS INTERFACE
                    // =====================================================
                    Text(
                        text = "Work & Service Address",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Provide your primary service location and address details where clients can hire you.",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xFF64748B)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Worker profile summary banner
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF0FDF4),
                        border = BorderStroke(1.dp, Color(0xFFBBF7D0))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF059669)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = uiState.fullName.firstOrNull()?.uppercase() ?: "W",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = uiState.fullName.ifBlank { "Worker" },
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF065F46)
                                )
                                Text(
                                    text = "${uiState.profession.ifBlank { "Skilled Professional" }} • ${uiState.experienceYears.ifBlank { "0" }} Yrs Exp",
                                    fontSize = 12.sp,
                                    color = Color(0xFF047857)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // 1. Street Address / House No. *
                    RequiredLabel(label = "Street Address / House No.")
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.streetAddress,
                        onValueChange = viewModel::onStreetAddressChanged,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("e.g. House No. 42, Sector 17–A", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        leadingIcon = { Icon(Icons.Outlined.Home, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(18.dp)) },
                        isError = uiState.streetAddressError != null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )
                    uiState.streetAddressError?.let { ErrorText(it) }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 2. Apartment, Floor, Landmark (Optional)
                    Text(
                        text = "Apartment, Floor, Landmark (Optional)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF334155)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.houseFlat,
                        onValueChange = viewModel::onHouseFlatChanged,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("e.g. Near City Garden, 2nd Floor", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        leadingIcon = { Icon(Icons.Outlined.LocationOn, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(18.dp)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // 3. City & State / Region *
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            RequiredLabel(label = "City")
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = uiState.city,
                                onValueChange = viewModel::onCityChanged,
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Chandigarh", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                                leadingIcon = { Icon(Icons.Outlined.LocationCity, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(18.dp)) },
                                isError = uiState.cityError != null,
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Right) }),
                                shape = RoundedCornerShape(8.dp),
                                colors = textFieldColors()
                            )
                            uiState.cityError?.let { ErrorText(it) }
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            RequiredLabel(label = "State / Region")
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = uiState.state,
                                onValueChange = viewModel::onStateChanged,
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Punjab", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                                leadingIcon = { Icon(Icons.Outlined.Map, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(18.dp)) },
                                isError = uiState.stateError != null,
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                                shape = RoundedCornerShape(8.dp),
                                colors = textFieldColors()
                            )
                            uiState.stateError?.let { ErrorText(it) }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 4. Postal / PIN Code *
                    RequiredLabel(label = "Postal / PIN Code")
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.postalCode,
                        onValueChange = viewModel::onPostalCodeChanged,
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("e.g. 160017", color = Color(0xFF94A3B8), fontSize = 14.sp) },
                        leadingIcon = { Icon(Icons.Outlined.PinDrop, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(18.dp)) },
                        isError = uiState.postalCodeError != null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                        shape = RoundedCornerShape(8.dp),
                        colors = textFieldColors()
                    )
                    uiState.postalCodeError?.let { ErrorText(it) }

                    Spacer(modifier = Modifier.height(28.dp))

                    // ACTION BAR FOR STEP 3 (ADDRESS / COMPLETE SETUP)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                viewModel.goToPreviousStep()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFF334155),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Back",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF334155)
                            )
                        }

                        Button(
                            onClick = {
                                viewModel.validateAndSubmit(onContinue)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            enabled = !uiState.isSubmitting,
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = KarmikaColors.Primary,
                                contentColor = Color.White
                            )
                        ) {
                            if (uiState.isSubmitting) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text(
                                    text = "Complete Setup",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "Complete Setup",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun createCameraImageUri(context: Context): Uri {
    val file = File(context.cacheDir, "worker_selfie_${System.currentTimeMillis()}.jpg")
    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        file
    )
}

@Composable
private fun RequiredLabel(label: String) {
    Text(
        text = buildAnnotatedString {
            append(label)
            append(" ")
            withStyle(SpanStyle(color = Color(0xFFDC2626), fontWeight = FontWeight.Bold)) {
                append("*")
            }
        },
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF334155)
    )
}

@Composable
private fun ErrorText(error: String) {
    Text(
        text = error,
        fontSize = 11.sp,
        color = Color(0xFFDC2626),
        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
    )
}

@Composable
private fun textFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = KarmikaColors.Primary,
    unfocusedBorderColor = Color(0xFFCBD5E1),
    focusedContainerColor = Color.White,
    unfocusedContainerColor = Color.White,
    errorBorderColor = Color(0xFFDC2626)
)
