package com.example.edr_app.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.statusBarsPadding
import com.example.edr_app.model.Alert

@Composable
fun AlertListScreen(
    alerts: List<Alert>,
    onAlertClick: (Alert) -> Unit
) {
    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            text = "🛡️ Mini EDR Dashboard",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(12.dp)
        )

        LazyColumn() {
            items(alerts) { alert ->
                AlertCard(
                    alert = alert,
                    onClick = { onAlertClick(alert) }
                )
            }
        }
    }
}