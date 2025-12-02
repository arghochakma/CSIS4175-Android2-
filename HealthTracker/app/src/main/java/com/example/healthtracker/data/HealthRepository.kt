package com.example.healthtracker.data

import kotlinx.coroutines.flow.Flow

class HealthRepository(
    private val entryDao: HealthEntryDao,
    private val goalDao: GoalDao,
    private val profileDao: UserProfileDao
) {

    // ---- Entries ----
    fun getAllEntries(): Flow<List<HealthEntry>> = entryDao.getAllEntries()

    suspend fun addEntry(entry: HealthEntry) {
        entryDao.insert(entry)
    }

    // ---- Goals ----
    fun getGoal(): Flow<Goal?> = goalDao.getGoalFlow()

    suspend fun saveGoal(goal: Goal) {
        goalDao.upsertGoal(goal)
    }

    // ---- Profile ----
    fun getProfile(): Flow<UserProfile?> = profileDao.getProfileFlow()

    suspend fun saveProfile(profile: UserProfile) {
        profileDao.upsertProfile(profile)
    }
}
