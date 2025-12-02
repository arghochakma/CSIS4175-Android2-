package com.example.healthtracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.healthtracker.HealthViewModel
import com.example.healthtracker.data.HealthEntry
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    viewModel: HealthViewModel,
    onBackClick: () -> Unit
) {
    val entriesState = viewModel.entries.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
    ) {
        Text(text = "History")

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(entriesState.value) { entry ->
                HistoryItem(entry)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}

@Composable
private fun HistoryItem(entry: HealthEntry) {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
    val dateText = dateFormat.format(Date(entry.timestamp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = dateText)

            entry.calories?.let { Text("Calories: $it") }
            entry.cardioMinutes?.let { Text("Cardio: $it min") }
            entry.weightKg?.let { Text("Weight: $it kg") }
            entry.distanceKm?.let { Text("Distance: $it km") }
            entry.strengthMinutes?.let { Text("Strength: $it min") }
            entry.bmi?.let { Text("BMI: $it") }
        }
    }
}
