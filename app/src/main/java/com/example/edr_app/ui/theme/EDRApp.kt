package com.example.edr_app.ui.theme

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.edr_app.viewmodel.AlertViewModel

@Composable
fun EDRApp() {

    val viewModel: AlertViewModel = viewModel()

    val alerts by viewModel.alerts.collectAsState()

    var selectedAlertId by remember { mutableStateOf<String?>(null) }

    val selectedAlert = alerts.find { it.id == selectedAlertId }

    if (selectedAlert == null) {
        AlertListScreen(
            alerts = alerts,
            onAlertClick = { selectedAlertId = it.id }
        )
    } else {
        AlertDetailScreen(
            alert = selectedAlert,
            onBack = { selectedAlertId = null },
            onUpdate = { newStatus ->
                viewModel.updateAlert(selectedAlert, newStatus)
            }
        )
    }
}