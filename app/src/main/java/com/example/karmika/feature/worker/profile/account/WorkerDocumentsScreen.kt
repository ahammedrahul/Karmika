package com.example.karmika.feature.worker.profile.account

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.karmika.feature.worker.profile.account.components.DocumentEmptyStateCard
import com.example.karmika.feature.worker.profile.account.components.DocumentFilterSearchBar
import com.example.karmika.feature.worker.profile.account.components.DocumentPreviewDialog
import com.example.karmika.feature.worker.profile.account.components.DocumentSummaryStatsBar
import com.example.karmika.feature.worker.profile.account.components.DocumentTypeQuickCard
import com.example.karmika.feature.worker.profile.account.components.SubmittedDocument
import com.example.karmika.feature.worker.profile.account.components.UploadDocumentDialog
import com.example.karmika.feature.worker.profile.account.components.UploadedDocumentItemCard

@Composable
fun WorkerDocumentsScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onUploadClick: () -> Unit = {},
) {
    var selectedTab by remember { mutableStateOf("All (0)") }
    var searchQuery by remember { mutableStateOf("") }

    var showUploadDialog by remember { mutableStateOf(false) }
    var dialogDocType by remember { mutableStateOf("Aadhaar Card (UIDAI)") }

    var submittedDocuments by remember {
        mutableStateOf(emptyList<SubmittedDocument>())
    }

    var previewUri by remember { mutableStateOf<String?>(null) }

    val isAadhaarUploaded = submittedDocuments.any { it.title.contains("Aadhaar", true) }
    val isPanUploaded = submittedDocuments.any { it.title.contains("PAN", true) }
    val isAddressUploaded = submittedDocuments.any { it.title.contains("Address", true) || it.title.contains("Location", true) }
    val isPvcUploaded = submittedDocuments.any { it.title.contains("Police", true) || it.title.contains("PVC", true) }

    fun openUploadModal(docType: String) {
        dialogDocType = docType
        showUploadDialog = true
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color(0xFF0F172A),
                    )
                }
                Text(
                    text = "Official Documents",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                )
            }
        },
        modifier = modifier,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // 1. Title Header & Subtitle
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = "Official Documents & Credentials",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF0F172A),
                )

                Text(
                    text = "Upload and manage mandatory government identity documents (Aadhaar, PAN), location & address proofs, police clearance certificates, and trade licenses.",
                    fontSize = 12.sp,
                    color = Color(0xFF64748B),
                    lineHeight = 16.sp,
                )
            }

            // 2. Quick Action Cards (2 Cards per Row)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Row 1: Aadhaar Card & PAN Card
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    DocumentTypeQuickCard(
                        title = "Aadhaar Card",
                        description = "Government UIDAI Identity. Clear scan of front & back.",
                        badgeText = "Required",
                        isRecommended = false,
                        isUploaded = isAadhaarUploaded,
                        icon = Icons.Outlined.Fingerprint,
                        actionText = "+ Upload Aadhaar",
                        onUploadClick = { openUploadModal("Aadhaar Card (UIDAI)") },
                        modifier = Modifier.weight(1f),
                    )

                    DocumentTypeQuickCard(
                        title = "PAN Card",
                        description = "Income Tax Department card. Required for payouts.",
                        badgeText = "Required",
                        isRecommended = false,
                        isUploaded = isPanUploaded,
                        icon = Icons.Outlined.CreditCard,
                        actionText = "+ Upload PAN Card",
                        onUploadClick = { openUploadModal("PAN Card (Income Tax)") },
                        modifier = Modifier.weight(1f),
                    )
                }

                // Row 2: Location / Address & Police Clearance (PVC)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    DocumentTypeQuickCard(
                        title = "Location / Address",
                        description = "Electricity bill, Rent agreement, or Voter ID.",
                        badgeText = "Required",
                        isRecommended = false,
                        isUploaded = isAddressUploaded,
                        icon = Icons.Outlined.LocationOn,
                        actionText = "+ Upload Address",
                        onUploadClick = { openUploadModal("Location / Address Proof") },
                        modifier = Modifier.weight(1f),
                    )

                    DocumentTypeQuickCard(
                        title = "Police Clearance (PVC)",
                        description = "Background check. Unlocks corporate & gated jobs.",
                        badgeText = "Recommended",
                        isRecommended = true,
                        isUploaded = isPvcUploaded,
                        icon = Icons.Outlined.Security,
                        actionText = "+ Upload PVC",
                        onUploadClick = { openUploadModal("Police Clearance (PVC)") },
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // 3. Summary Stats Banner
            DocumentSummaryStatsBar(
                totalDocuments = submittedDocuments.size,
                verifiedCount = submittedDocuments.count { it.status == "Verified" },
                underVerificationCount = submittedDocuments.count { it.status == "Under Review" },
                actionRequiredCount = submittedDocuments.count { it.status == "Action Required" },
            )

            // 4. Search Bar & Filter Tabs
            DocumentFilterSearchBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it },
            )

            // 5. Submitted Documents List or Empty State Container
            if (submittedDocuments.isNotEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    submittedDocuments.forEach { doc ->
                        UploadedDocumentItemCard(
                            document = doc,
                            onPreviewClick = { uri -> previewUri = uri },
                            onDeleteClick = {
                                submittedDocuments = submittedDocuments.filter { it.id != doc.id }
                            },
                        )
                    }
                }
            } else {
                DocumentEmptyStateCard(
                    onUploadFirstDocument = { openUploadModal("Aadhaar Card (UIDAI)") },
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // Upload Compliance Document Modal
        if (showUploadDialog) {
            UploadDocumentDialog(
                initialDocumentType = dialogDocType,
                onDismiss = { showUploadDialog = false },
                onSubmit = { docType, docNum, fileUri ->
                    showUploadDialog = false
                    val title = when {
                        docType.contains("Aadhaar", true) -> "Aadhaar Card"
                        docType.contains("PAN", true) -> "PAN Card"
                        docType.contains("Address", true) || docType.contains("Location", true) -> "Location / Address"
                        else -> "Police Clearance (PVC)"
                    }
                    val isMandatory = !docType.contains("Recommended", true)

                    val newDoc = SubmittedDocument(
                        title = title,
                        documentNumber = docNum,
                        fileUri = fileUri,
                        status = "Under Review",
                        uploadDate = "11/28/2026",
                        isMandatory = isMandatory,
                    )
                    submittedDocuments = submittedDocuments + newDoc
                    onUploadClick()
                },
            )
        }

        // Document Preview Dialog
        if (previewUri != null) {
            DocumentPreviewDialog(
                fileUri = previewUri,
                onDismiss = { previewUri = null },
            )
        }
    }
}

@Preview
@Composable
private fun WorkerDocumentsScreenPreview() {
    WorkerDocumentsScreen()
}
