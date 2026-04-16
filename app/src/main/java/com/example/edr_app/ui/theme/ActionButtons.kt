package com.example.edr_app.ui.theme

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.edr_app.model.Alert
import com.example.edr_app.model.AlertStatus
import com.example.edr_app.model.Severity

@Composable
fun ActionButtons(
    alert: Alert,
    onUpdate: (AlertStatus) -> Unit
) {
    when (alert.severity) {

        Severity.HIGH -> {
            Button(onClick = {
                onUpdate(AlertStatus.SUPPRESSED)
            }) {
                Text("🛑 Isolate / Suppress")
            }

            Button(onClick = {
                onUpdate(AlertStatus.INVESTIGATING)
            }) {
                Text("💀 Investigate Process")
            }
        }

        Severity.MEDIUM -> {
            Button(onClick = {
                onUpdate(AlertStatus.INVESTIGATING)
            }) {
                Text("🔍 Investigate")
            }
        }

        Severity.LOW -> {
            Button(onClick = {
                onUpdate(AlertStatus.RESOLVED)
            }) {
                Text("✅ Dismiss")
            }
        }
    }
}