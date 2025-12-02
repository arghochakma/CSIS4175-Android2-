package com.example.healthtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.healthtracker.ui.theme.HealthTrackerTheme
import com.example.healthtracker.HealthTrackerApp   // 👈 NOTE: no ".ui." here

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HealthTrackerTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    HealthTrackerApp()
                }
            }
        }
    }
}
