package com.example.healthtracker.data

class AuthRepository(
    private val userDao: UserDao
) {

    suspend fun registerUser(name: String, email: String, password: String): Result<Unit> {
        if (email.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Email and password cannot be empty"))
        }

        val existing = userDao.getUserByEmail(email)
        if (existing != null) {
            return Result.failure(IllegalStateException("User already exists"))
        }

        val user = User(
            name = name.trim(),
            email = email.trim(),
            password = password // no hashing here; just a demo
        )
        userDao.insert(user)
        return Result.success(Unit)
    }

    suspend fun login(email: String, password: String): Result<User> {
        val user = userDao.getUserByEmail(email.trim())
            ?: return Result.failure(IllegalArgumentException("User not found"))

        if (user.password != password) {
            return Result.failure(IllegalArgumentException("Incorrect password"))
        }
        return Result.success(user)
    }

    suspend fun resetPassword(email: String, newPassword: String): Result<Unit> {
        val user = userDao.getUserByEmail(email.trim())
            ?: return Result.failure(IllegalArgumentException("User not found"))

        if (newPassword.isBlank()) {
            return Result.failure(IllegalArgumentException("New password cannot be empty"))
        }

        userDao.updatePassword(email.trim(), newPassword)
        return Result.success(Unit)
    }
}
