package com.example.healthtracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        HealthEntry::class,
        User::class,
        Goal::class,
        UserProfile::class      // ✅ NEW
    ],
    version = 4,                // ✅ bump version
    exportSchema = false
)
abstract class HealthTrackerDatabase : RoomDatabase() {

    abstract fun healthEntryDao(): HealthEntryDao
    abstract fun userDao(): UserDao
    abstract fun goalDao(): GoalDao
    abstract fun userProfileDao(): UserProfileDao   // ✅ NEW

    companion object {
        @Volatile
        private var INSTANCE: HealthTrackerDatabase? = null

        fun getInstance(context: Context): HealthTrackerDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    HealthTrackerDatabase::class.java,
                    "health_tracker.db"
                )
                    .fallbackToDestructiveMigration()   // ok for dev
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
