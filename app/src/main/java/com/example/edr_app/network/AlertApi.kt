package com.example.edr_app.network

import retrofit2.http.*

data class AlertDto(
    val id: String,
    val title: String,
    val description: String,
    val severity: String,
    val timestamp: String,
    val source: String,
    val status: String
)

interface AlertApi {

    @GET("alerts")
    suspend fun getAlerts(): List<AlertDto>

    @GET("alerts/{id}")
    suspend fun getAlert(@Path("id") id: String): AlertDto

    @PATCH("alerts/{id}")
    suspend fun updateAlert(
        @Path("id") id: String,
        @Body body: Map<String, String>
    ): AlertDto
}