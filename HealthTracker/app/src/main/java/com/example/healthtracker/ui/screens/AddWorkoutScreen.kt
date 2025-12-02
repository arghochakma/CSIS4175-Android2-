package com.example.healthtracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.healthtracker.HealthViewModel

@Composable
fun AddWorkoutScreen(   // now acts as "Set Goals" screen
    viewModel: HealthViewModel,
    onBackClick: () -> Unit
) {
    var caloriesText by remember { mutableStateOf("") }
    var cardioText by remember { mutableStateOf("") }
    var weightText by remember { mutableStateOf("") }
    var distanceText by remember { mutableStateOf("") }
    var strengthText by remember { mutableStateOf("") }
    var bmiText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
    ) {
        Text(text = "Set Your Goals")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = caloriesText,
            onValueChange = { caloriesText = it },
            label = { Text("Calories Goal") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = cardioText,
            onValueChange = { cardioText = it },
            label = { Text("Cardio Goal (min)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = weightText,
            onValueChange = { weightText = it },
            label = { Text("Weight Goal (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = distanceText,
            onValueChange = { distanceText = it },
            label = { Text("Distance Goal (km)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = strengthText,
            onValueChange = { strengthText = it },
            label = { Text("Strength Goal (min)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = bmiText,
            onValueChange = { bmiText = it },
            label = { Text("BMI Goal") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.saveGoal(
                    calories = caloriesText.toFloatOrNull(),
                    cardioMinutes = cardioText.toFloatOrNull(),
                    weightKg = weightText.toFloatOrNull(),
                    distanceKm = distanceText.toFloatOrNull(),
                    strengthMinutes = strengthText.toFloatOrNull(),
                    bmi = bmiText.toFloatOrNull()
                )
                onBackClick() // go back to dashboard
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Goals")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onBackClick, modifier = Modifier.fillMaxWidth()) {
            Text("Back")
        }
    }
}
