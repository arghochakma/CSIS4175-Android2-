package com.example.healthtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "health_entries")
data class HealthEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),

    val calories: Int? = null,
    val cardioMinutes: Int? = null,
    val weightKg: Float? = null,
    val distanceKm: Float? = null,
    val strengthMinutes: Int? = null,
    val bmi: Float? = null
)