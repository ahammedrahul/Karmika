package com.example.karmika.feature.customer.home.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeHeader(
    customerName: String
) {
    // Show "there" as fallback while session loads
    val displayName = customerName.ifBlank { "there" }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 4.dp)
    ) {
        Text(
            text = buildAnnotatedString {
                append("Hello, ")
                withStyle(
                    SpanStyle(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0D6338)
                    )
                ) {
                    append(displayName)
                }
                append(" 👋")
            },
            style = MaterialTheme.typography.headlineSmall.copy(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A)
            )
        )

        Text(
            text = "What service do you need today?",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 13.sp,
                color = Color(0xFF64748B)
            ),
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}
