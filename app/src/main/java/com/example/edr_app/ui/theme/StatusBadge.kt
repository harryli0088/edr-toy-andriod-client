package com.example.edr_app.ui.theme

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
import com.example.edr_app.model.AlertStatus

@Composable
fun StatusBadge(status: AlertStatus) {
    val (bgColor, textColor) = when (status) {
        AlertStatus.OPEN -> Color(0xFFE3F2FD) to Color(0xFF1565C0)          // blue
        AlertStatus.INVESTIGATING -> Color(0xFFFFF3E0) to Color(0xFFEF6C00) // orange
        AlertStatus.RESOLVED -> Color(0xFFE8F5E9) to Color(0xFF2E7D32)      // green
        AlertStatus.SUPPRESSED -> Color(0xFFFFEBEE) to Color(0xFFC62828)    // red
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = status.name,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}