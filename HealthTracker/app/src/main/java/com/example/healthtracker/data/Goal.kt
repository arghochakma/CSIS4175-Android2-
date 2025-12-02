package com.example.healthtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "goals")
data class Goal(
    @PrimaryKey val id: Int = 1,  // single row table
    val calories: Float? = null,
    val cardioMinutes: Float? = null,
    val weightKg: Float? = null,
    val distanceKm: Float? = null,
    val strengthMinutes: Float? = null,
    val bmi: Float? = null
)
