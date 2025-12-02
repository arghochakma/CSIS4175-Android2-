package com.example.healthtracker.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.text.style.TextAlign
import com.example.healthtracker.HealthViewModel

@Composable
fun HomeScreen(
    viewModel: HealthViewModel,
    onAddGoalClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val goalState by viewModel.goal.collectAsState()
    val profileState by viewModel.profile.collectAsState()

    // CURRENT values (user input)
    var caloriesCurrent by rememberSaveable { mutableStateOf("") }
    var cardioCurrent by rememberSaveable { mutableStateOf("") }
    var weightCurrent by rememberSaveable { mutableStateOf("") }
    var distanceCurrent by rememberSaveable { mutableStateOf("") }
    var strengthCurrent by rememberSaveable { mutableStateOf("") }

    // --- BMI auto-calculation ---
    val heightMeters = (profileState?.heightCm ?: 0f) / 100f
    val bmiComputed: Float? = remember(heightMeters, weightCurrent) {
        val weight = weightCurrent.toFloatOrNull()
        if (weight != null && heightMeters > 0f) {
            weight / (heightMeters * heightMeters)
        } else null
    }

    // Goal & current values for graph
    val goalValues = listOf(
        goalState?.calories,
        goalState?.cardioMinutes,
        goalState?.weightKg,
        goalState?.distanceKm,
        goalState?.strengthMinutes,
        goalState?.bmi
    )

    val currentValues = listOf(
        caloriesCurrent.toFloatOrNull(),
        cardioCurrent.toFloatOrNull(),
        weightCurrent.toFloatOrNull(),
        distanceCurrent.toFloatOrNull(),
        strengthCurrent.toFloatOrNull(),
        bmiComputed // 👈 BMI uses auto-calculated value
    )

    val metricLabels = listOf("Cal", "Card", "Wgt", "Dist", "Str", "BMI")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Top row: Profile + Logout
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(onClick = onProfileClick) {
                Text("Profile")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = onLogout) {
                Text("Logout")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Health Tracker",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Dashboard",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = when {
                goalState == null -> "No goals set yet. Tap 'Set Goals' to create your targets."
                profileState?.heightCm == null -> "Set your height in Profile to enable BMI calculation."
                else -> "Goals loaded. Enter your current progress. BMI is calculated automatically."
            },
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                MetricRowCurrent(
                    label = "Calories",
                    goalValue = goalState?.calories,
                    currentText = caloriesCurrent,
                    onCurrentChange = { caloriesCurrent = it }
                )
                MetricRowCurrent(
                    label = "Cardio (min)",
                    goalValue = goalState?.cardioMinutes,
                    currentText = cardioCurrent,
                    onCurrentChange = { cardioCurrent = it }
                )
                MetricRowCurrent(
                    label = "Weight (kg)",
                    goalValue = goalState?.weightKg,
                    currentText = weightCurrent,
                    onCurrentChange = { weightCurrent = it }
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                MetricRowCurrent(
                    label = "Distance (km)",
                    goalValue = goalState?.distanceKm,
                    currentText = distanceCurrent,
                    onCurrentChange = { distanceCurrent = it }
                )
                MetricRowCurrent(
                    label = "Strength (min)",
                    goalValue = goalState?.strengthMinutes,
                    currentText = strengthCurrent,
                    onCurrentChange = { strengthCurrent = it }
                )
                MetricRowBmi(
                    goalValue = goalState?.bmi,
                    bmiValue = bmiComputed
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Axes
                drawLine(
                    color = Color.Gray,
                    start = androidx.compose.ui.geometry.Offset(0f, h),
                    end = androidx.compose.ui.geometry.Offset(w, h),
                    strokeWidth = 4f
                )
                drawLine(
                    color = Color.Gray,
                    start = androidx.compose.ui.geometry.Offset(0f, h),
                    end = androidx.compose.ui.geometry.Offset(0f, 0f),
                    strokeWidth = 4f
                )

                val count = goalValues.size
                if (count == 0) return@Canvas

                val barAreaWidth = w * 0.9f
                val groupWidth = barAreaWidth / count
                val barWidth = groupWidth / 3f
                val startX = (w - barAreaWidth) / 2f
                val maxBarHeight = h * 0.7f

                val labelPaint = android.graphics.Paint().apply {
                    color = android.graphics.Color.DKGRAY
                    textSize = 28f
                    textAlign = android.graphics.Paint.Align.CENTER
                    isAntiAlias = true
                }

                repeat(count) { index ->
                    val goalVal = goalValues[index] ?: 0f
                    val currentVal = currentValues[index] ?: 0f

                    if (goalVal <= 0f) return@repeat

                    val goalNorm = 1f
                    val currentNorm = (currentVal / goalVal).coerceIn(0f, 1f)

                    val goalHeight = maxBarHeight * goalNorm
                    val currentHeight = maxBarHeight * currentNorm

                    val groupStartX = startX + index * groupWidth
                    val goalLeft = groupStartX + barWidth * 0.5f
                    val currentLeft = groupStartX + barWidth * 1.8f

                    val goalTop = h - goalHeight
                    val currentTop = h - currentHeight

                    val goalSize = androidx.compose.ui.geometry.Size(barWidth, goalHeight)
                    val currentSize = androidx.compose.ui.geometry.Size(barWidth, currentHeight)

                    // goal bar
                    drawRect(
                        color = Color(0xFFBBBBBB),
                        topLeft = androidx.compose.ui.geometry.Offset(goalLeft, goalTop),
                        size = goalSize
                    )
                    // current bar
                    drawRect(
                        color = Color(0xFF555555),
                        topLeft = androidx.compose.ui.geometry.Offset(currentLeft, currentTop),
                        size = currentSize
                    )

                    // Labels under each bar group
                    val label = metricLabels.getOrNull(index) ?: ""
                    val labelX = groupStartX + groupWidth / 2f
                    val labelY = h - 4f

                    drawContext.canvas.nativeCanvas.drawText(
                        label,
                        labelX,
                        labelY,
                        labelPaint
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Goal (light, 100%) vs Current (% of goal, dark)",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onAddGoalClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Set Goals")
        }
    }
}

@Composable
fun MetricRowCurrent(
    label: String,
    goalValue: Float?,
    currentText: String,
    onCurrentChange: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .border(1.dp, Color.Gray, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "+", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, style = MaterialTheme.typography.bodyLarge)

            Text(
                text = "Goal: ${goalValue ?: "--"}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(
                value = currentText,
                onValueChange = onCurrentChange,
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                placeholder = { Text("Current") }
            )
        }
    }
}

@Composable
fun MetricRowBmi(
    goalValue: Float?,
    bmiValue: Float?
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .border(1.dp, Color.Gray, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "+", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(text = "BMI", style = MaterialTheme.typography.bodyLarge)

            Text(
                text = "Goal: ${goalValue ?: "--"}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Current: ${
                    bmiValue?.let { String.format("%.1f", it) } ?: "--"
                }",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
