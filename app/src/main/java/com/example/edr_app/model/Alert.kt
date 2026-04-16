package com.example.edr_app.model

enum class Severity { LOW, MEDIUM, HIGH }

enum class AlertStatus { OPEN, INVESTIGATING, RESOLVED, SUPPRESSED }

data class Alert(
    val id: String,
    val title: String,
    val description: String,
    val severity: Severity,
    val timestamp: String,
    val source: String,
    val status: AlertStatus
)