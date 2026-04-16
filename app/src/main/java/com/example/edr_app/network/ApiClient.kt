package com.example.edr_app.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    // Emulator → localhost on your computer
    private const val BASE_URL = "http://10.0.2.2:3000/"

    val api: AlertApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(AlertApi::class.java)
}