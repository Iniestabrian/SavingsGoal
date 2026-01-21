package com.coopbank.goal.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FilterChipItem(text: String, isSelected: Boolean) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        // Border color changes based on selection
        border = BorderStroke(
            width = 1.dp,
            color = if (isSelected) Color(0xFFDCEDC8) else Color(0xFFE0E0E0)
        ),
        // Background color changes (Light Green for selected, White for others)
        color = if (isSelected) Color(0xFFF1F8E9) else Color.White,
        modifier = Modifier.clickable { /* TODO: Add filter logic here */ }
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color(0xFF33691E) else Color.Black
        )
    }
}