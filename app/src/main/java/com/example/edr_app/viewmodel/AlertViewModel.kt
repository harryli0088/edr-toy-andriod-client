package com.example.edr_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.edr_app.model.*
import com.example.edr_app.network.ApiClient
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AlertViewModel : ViewModel() {

    private val _alerts = MutableStateFlow<List<Alert>>(emptyList())
    val alerts: StateFlow<List<Alert>> = _alerts

    init {
        startPolling()
    }

    private fun startPolling() {
        viewModelScope.launch {
            while (true) {
                println("Fetching alerts...")
                try {
                    val response = ApiClient.api.getAlerts()

                    _alerts.value = response.map {
                        Alert(
                            id = it.id,
                            title = it.title,
                            description = it.description,
                            severity = Severity.valueOf(it.severity),
                            timestamp = it.timestamp,
                            source = it.source,
                            status = AlertStatus.valueOf(it.status)
                        )
                    }

                } catch (e: Exception) {
                    e.printStackTrace()
                }

                delay(5000)
            }
        }
    }

    fun updateAlert(alert: Alert, newStatus: AlertStatus) {
        // 1. Immediately update UI (optimistic update)
        _alerts.value = _alerts.value.map {
            if (it.id == alert.id) it.copy(status = newStatus) else it
        }

        // 2. Send update to backend
        viewModelScope.launch {
            try {
                ApiClient.api.updateAlert(
                    alert.id,
                    mapOf("status" to newStatus.name)
                )
            } catch (e: Exception) {
                e.printStackTrace()

                // 3. OPTIONAL: rollback if API fails
                _alerts.value = _alerts.value.map {
                    if (it.id == alert.id) it.copy(status = alert.status) else it
                }
            }
        }
    }
}