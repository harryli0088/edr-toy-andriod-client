package com.example.edr_app.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edr_app.model.Alert
import com.example.edr_app.model.Severity

@Composable
fun AlertCard(alert: Alert, onClick: () -> Unit) {
    val color = when (alert.severity) {
        Severity.HIGH -> Color.Red
        Severity.MEDIUM -> Color(0xFFFFA500)
        Severity.LOW -> Color.Gray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        border = BorderStroke(1.dp, color),
        onClick = onClick,
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(alert.title, fontWeight = FontWeight.Bold, color = color)
            Text(alert.description)
            Text("Source: ${alert.source}", fontSize = 12.sp)
            Row(
                modifier = Modifier.padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusBadge(alert.status)
            }
            Text(alert.timestamp, fontSize = 10.sp, color = Color.Gray)
        }
    }
}