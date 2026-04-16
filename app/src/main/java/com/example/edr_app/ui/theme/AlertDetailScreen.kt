package com.example.edr_app.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edr_app.model.Alert
import com.example.edr_app.model.AlertStatus
import com.example.edr_app.model.Severity

@Composable
fun AlertDetailScreen(
    alert: Alert,
    onBack: () -> Unit,
    onUpdate: (AlertStatus) -> Unit
) {
    val color = when (alert.severity) {
        Severity.HIGH -> Color.Red
        Severity.MEDIUM -> Color(0xFFFFA500)
        Severity.LOW -> Color.Gray
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        Spacer(modifier = Modifier.height(12.dp))

        Text(alert.title, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = color)
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.padding(top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatusBadge(alert.status)
        }
        Text("Severity: ${alert.severity}")
        Text("Source: ${alert.source}")
        Text("Time: ${alert.timestamp}")

        Spacer(modifier = Modifier.height(12.dp))

        Text("Description:")
        Text(alert.description)

        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    BorderStroke(1.dp, Color.LightGray),
                    shape = RectangleShape
                ),
            color = Color(0xFFF5F5F5) // light gray background
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    "Recommended Actions:",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                ActionButtons(alert, onUpdate)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(onClick = onBack) {
            Text("Back")
        }
    }
}