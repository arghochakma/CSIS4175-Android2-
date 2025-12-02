package com.example.healthtracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.healthtracker.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HealthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HealthRepository

    private val _entries = MutableStateFlow<List<HealthEntry>>(emptyList())
    val entries: StateFlow<List<HealthEntry>> = _entries

    private val _goal = MutableStateFlow<Goal?>(null)
    val goal: StateFlow<Goal?> = _goal

    private val _profile = MutableStateFlow<UserProfile?>(null)
    val profile: StateFlow<UserProfile?> = _profile

    init {
        val db = HealthTrackerDatabase.getInstance(application)
        repository = HealthRepository(
            entryDao = db.healthEntryDao(),
            goalDao = db.goalDao(),
            profileDao = db.userProfileDao()
        )

        viewModelScope.launch {
            repository.getAllEntries().collectLatest { list ->
                _entries.value = list
            }
        }

        viewModelScope.launch {
            repository.getGoal().collectLatest { g ->
                _goal.value = g
            }
        }

        viewModelScope.launch {
            repository.getProfile().collectLatest { p ->
                _profile.value = p
            }
        }
    }

    fun addEntry(
        calories: Int?,
        cardioMinutes: Int?,
        weightKg: Float?,
        distanceKm: Float?,
        strengthMinutes: Int?,
        bmi: Float?
    ) {
        viewModelScope.launch {
            val entry = HealthEntry(
                calories = calories,
                cardioMinutes = cardioMinutes,
                weightKg = weightKg,
                distanceKm = distanceKm,
                strengthMinutes = strengthMinutes,
                bmi = bmi
            )
            repository.addEntry(entry)
        }
    }

    fun saveGoal(
        calories: Float?,
        cardioMinutes: Float?,
        weightKg: Float?,
        distanceKm: Float?,
        strengthMinutes: Float?,
        bmi: Float?
    ) {
        viewModelScope.launch {
            val goal = Goal(
                id = 1,
                calories = calories,
                cardioMinutes = cardioMinutes,
                weightKg = weightKg,
                distanceKm = distanceKm,
                strengthMinutes = strengthMinutes,
                bmi = bmi
            )
            repository.saveGoal(goal)
        }
    }

    fun saveProfile(name: String?, heightCm: Float?) {
        viewModelScope.launch {
            val profile = UserProfile(
                id = 1,
                name = name?.takeIf { it.isNotBlank() },
                heightCm = heightCm
            )
            repository.saveProfile(profile)
        }
    }
}
