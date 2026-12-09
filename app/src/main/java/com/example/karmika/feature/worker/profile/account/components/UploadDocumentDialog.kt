package com.example.karmika.feature.worker.profile.account.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.material.icons.outlined.Upload
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
fun UploadDocumentDialog(
    modifier: Modifier = Modifier,
    initialDocumentType: String = "Aadhaar Card (UIDAI)",
    onDismiss: () -> Unit,
    onSubmit: (documentType: String, documentNumber: String, fileUri: String?) -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        UploadDocumentDialogContent(
            initialDocumentType = initialDocumentType,
            onDismiss = onDismiss,
            onSubmit = onSubmit,
            modifier = modifier,
        )
    }
}

@Composable
fun UploadDocumentDialogContent(
    modifier: Modifier = Modifier,
    initialDocumentType: String = "Aadhaar Card (UIDAI)",
    onDismiss: () -> Unit,
    onSubmit: (documentType: String, documentNumber: String, fileUri: String?) -> Unit,
) {
    val documentTypes = listOf(
        "Aadhaar Card (UIDAI)",
        "PAN Card",
        "Location / Address Proof",
        "Police Clearance (PVC)",
        "Trade License / Skill Certificate",
    )

    var selectedType by remember { mutableStateOf(initialDocumentType) }
    var isDropdownExpanded by remember { mutableStateOf(false) }

    var documentNumber by remember { mutableStateOf("") }
    var selectedFileUri by remember { mutableStateOf<Uri?>(null) }
    var selectedFileName by remember { mutableStateOf<String?>(null) }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
    ) { uri: Uri? ->
        if (uri != null) {
            selectedFileUri = uri
            selectedFileName = uri.lastPathSegment ?: "Document_Scan.pdf"
        }
    }

    val isAadhaar = selectedType.contains("Aadhaar", ignoreCase = true)

    val numberLabel = when {
        isAadhaar -> "12-Digit Aadhaar Number *"
        selectedType.contains("PAN", ignoreCase = true) -> "10-Digit PAN Number *"
        selectedType.contains("Location", ignoreCase = true) || selectedType.contains("Address", ignoreCase = true) -> "Document Reference Number *"
        selectedType.contains("Police", ignoreCase = true) || selectedType.contains("PVC", ignoreCase = true) -> "Police Clearance Certificate No. *"
        else -> "Document Number *"
    }

    val numberPlaceholder = when {
        isAadhaar -> "e.g. 5489 1234 5678"
        selectedType.contains("PAN", ignoreCase = true) -> "e.g. ABCDE 1234 F"
        else -> "e.g. DOC-54891234"
    }

    val numberHelperText = when {
        isAadhaar -> "UIDAI Aadhaar number as shown on the card (Numbers only)"
        selectedType.contains("PAN", ignoreCase = true) -> "Permanent Account Number issued by Income Tax Dept."
        else -> "Enter official reference number as shown on the document"
    }

    val isFormValid = selectedType.isNotBlank() && documentNumber.isNotBlank() && selectedFileUri != null

    Surface(
        modifier = modifier
            .fillMaxWidth(0.92f)
            .clip(RoundedCornerShape(16.dp)),
        color = Color.White,
        shadowElevation = 8.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Header Row: Icon + Title/Subtitle + Close Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .background(Color(0xFFF3E8FF), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FileUpload,
                            contentDescription = null,
                            tint = Color(0xFFD946EF),
                            modifier = Modifier.size(18.dp),
                        )
                    }

                    Column {
                        Text(
                            text = "Upload Compliance Document",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F172A),
                        )
                        Text(
                            text = "Verified by Karmika administrative inspection",
                            fontSize = 10.5.sp,
                            color = Color(0xFF64748B),
                        )
                    }
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(26.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = Color(0xFF94A3B8),
                        modifier = Modifier.size(18.dp),
                    )
                }
            }

            HorizontalDivider(color = Color(0xFFF1F5F9))

            // Field 1: Select Document Type
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Select Document Type *",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF334155),
                )

                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = selectedType,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = null,
                                tint = Color(0xFF64748B),
                                modifier = Modifier.clickable { isDropdownExpanded = !isDropdownExpanded },
                            )
                        },
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF10B981),
                            unfocusedBorderColor = Color(0xFFCBD5E1),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { isDropdownExpanded = true },
                    )

                    DropdownMenu(
                        expanded = isDropdownExpanded,
                        onDismissRequest = { isDropdownExpanded = false },
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .background(Color.White),
                    ) {
                        documentTypes.forEach { type ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = type,
                                        fontSize = 12.5.sp,
                                        fontWeight = if (type == selectedType) FontWeight.Bold else FontWeight.Normal,
                                        color = if (type == selectedType) Color(0xFF059669) else Color(0xFF0F172A),
                                    )
                                },
                                onClick = {
                                    selectedType = type
                                    isDropdownExpanded = false
                                },
                            )
                        }
                    }
                }
            }

            // Field 2: Document Number
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = numberLabel,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF334155),
                )

                OutlinedTextField(
                    value = documentNumber,
                    onValueChange = { input ->
                        if (isAadhaar) {
                            // Digits only, max 12 digits
                            documentNumber = input.filter { it.isDigit() }.take(12)
                        } else {
                            documentNumber = input
                        }
                    },
                    placeholder = {
                        Text(
                            text = numberPlaceholder,
                            fontSize = 12.sp,
                            color = Color(0xFF94A3B8),
                        )
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = if (isAadhaar) KeyboardType.Number else KeyboardType.Text,
                    ),
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF10B981),
                        unfocusedBorderColor = Color(0xFFCBD5E1),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )

                Text(
                    text = numberHelperText,
                    fontSize = 10.5.sp,
                    color = Color(0xFF94A3B8),
                )
            }

            // Field 3: Upload Scanned Copy / Photo Box
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Upload Scanned Copy / Photo *",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF334155),
                )

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { filePickerLauncher.launch("*/*") },
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color(0xFFDCFCE7), CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = if (selectedFileUri != null) Icons.Outlined.CheckCircle else Icons.Outlined.Upload,
                                contentDescription = null,
                                tint = Color(0xFF059669),
                                modifier = Modifier.size(18.dp),
                            )
                        }

                        if (selectedFileName != null) {
                            Text(
                                text = "Selected: $selectedFileName",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF059669),
                            )
                        } else {
                            Text(
                                text = "Click or drag document to upload",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F172A),
                            )

                            Text(
                                text = "Accepted formats: JPG, PNG, WebP, or PDF (Max 10MB)",
                                fontSize = 10.5.sp,
                                color = Color(0xFF64748B),
                            )
                        }
                    }
                }
            }

            // Bottom Buttons Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                    modifier = Modifier.height(38.dp),
                ) {
                    Text(
                        text = "Cancel",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF475569),
                    )
                }

                Button(
                    onClick = {
                        if (isFormValid) {
                            onSubmit(
                                selectedType,
                                documentNumber,
                                selectedFileUri?.toString(),
                            )
                        }
                    },
                    enabled = isFormValid,
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF059669),
                        contentColor = Color.White,
                        disabledContainerColor = Color(0xFFE2E8F0),
                        disabledContentColor = Color(0xFF94A3B8),
                    ),
                    modifier = Modifier.height(38.dp),
                ) {
                    Text(
                        text = "Upload",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun UploadDocumentDialogPreview() {
    UploadDocumentDialogContent(
        onDismiss = {},
        onSubmit = { _, _, _ -> },
    )
}
