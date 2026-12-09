package com.example.karmika.feature.worker.profile.account.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DocumentFilterSearchBar(
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val filterTabs = listOf(
        "All (0)",
        "Identity Proofs",
        "Location & Address",
        "Police Verification",
        "Skills & Licenses",
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Search Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = {
                Text(
                    text = "Search documents by name or number.",
                    fontSize = 12.sp,
                    color = Color(0xFF94A3B8),
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = "Search",
                    tint = Color(0xFF64748B),
                    modifier = Modifier.size(18.dp),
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
                .height(48.dp),
        )

        // Filter Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            filterTabs.forEach { tabName ->
                val isSelected = tabName == selectedTab
                val containerBg = if (isSelected) Color(0xFFDCFCE7) else Color.White
                val textColor = if (isSelected) Color(0xFF059669) else Color(0xFF64748B)
                val borderColor = if (isSelected) Color(0xFF86EFAC) else Color(0xFFE2E8F0)

                Surface(
                    onClick = { onTabSelected(tabName) },
                    shape = RoundedCornerShape(20.dp),
                    color = containerBg,
                    border = BorderStroke(1.dp, borderColor),
                ) {
                    Text(
                        text = tabName,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = textColor,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun DocumentFilterSearchBarPreview() {
    DocumentFilterSearchBar(
        selectedTab = "All (0)",
        onTabSelected = {},
        searchQuery = "",
        onSearchQueryChange = {},
    )
}
