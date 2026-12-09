package com.example.karmika.feature.company.dashboard.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class RequestFilter(val label: String) {
    ALL("All"), NEW("New"), EMERGENCY("Emergency"), ASSIGNED("Assigned"),
}

@Composable
fun NewServiceRequestsCard(
    requestCount: Int = 0,
    onViewAll: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var selectedFilter by remember { mutableStateOf(RequestFilter.ALL) }
    var selectedService by remember { mutableStateOf("All Services") }
    var selectedPeriod by remember { mutableStateOf("Today") }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE7EDF4)),
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("New Service Requests", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF142033))
                TextButtonLabel("View all →", onViewAll)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    RequestFilter.entries.forEach { filter ->
                        RequestFilterChip(
                            label = "${filter.label} (${if (filter == RequestFilter.ALL) requestCount else 0})",
                            selected = selectedFilter == filter,
                            onClick = { selectedFilter = filter },
                        )
                    }
                }
                Spacer(Modifier.padding(start = 4.dp))
                CompactDropdown(selectedService, listOf("All Services", "Cleaning", "Electrical", "Plumbing")) { selectedService = it }
                Spacer(Modifier.padding(start = 6.dp))
                CompactDropdown(selectedPeriod, listOf("Today", "This Week", "This Month")) { selectedPeriod = it }
            }

            Surface(
                modifier = Modifier.fillMaxWidth().height(190.dp),
                shape = RoundedCornerShape(10.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFDCE5EF)),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF1F7F5),
                    ) {
                        Box(Modifier.padding(10.dp), contentAlignment = Alignment.Center) {
                            androidx.compose.material3.Icon(
                                imageVector = Icons.Outlined.Description,
                                contentDescription = null,
                                tint = Color(0xFF07966A),
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("No Service Requests Yet", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF26364A))
                    Spacer(Modifier.height(5.dp))
                    Text(
                        "Customer bookings will appear here.",
                        fontSize = 12.sp,
                        color = Color(0xFF64748B),
                    )
                }
            }
        }
    }
}

@Composable
private fun RequestFilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (selected) Color(0xFF059669) else Color(0xFFF1F5F9),
        contentColor = if (selected) Color.White else Color(0xFF34445A),
    ) {
        Text(label, modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp), fontSize = 11.sp, maxLines = 1)
    }
}

@Composable
private fun CompactDropdown(value: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Surface(
            onClick = { expanded = true },
            shape = RoundedCornerShape(9.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFD4DEE9)),
        ) {
            Text("$value  ▾", modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp), fontSize = 11.sp, maxLines = 1)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(text = { Text(option) }, onClick = { onSelect(option); expanded = false })
            }
        }
    }
}

@Composable
private fun TextButtonLabel(text: String, onClick: () -> Unit) {
    Surface(onClick = onClick, color = Color.Transparent) {
        Text(text, color = Color(0xFF059669), fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}
