package com.example.healthtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,  // single row
    val name: String? = null,
    val heightCm: Float? = null
)
