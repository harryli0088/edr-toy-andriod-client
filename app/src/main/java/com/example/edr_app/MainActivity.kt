package com.example.edr_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.edr_app.ui.theme.EDRApp
import com.example.edr_app.ui.theme.EDRAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            EDRAppTheme {
                EDRApp()
            }
        }
    }
}