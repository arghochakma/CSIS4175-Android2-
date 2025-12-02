package com.example.healthtracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.healthtracker.data.AuthRepository
import com.example.healthtracker.data.HealthTrackerDatabase
import com.example.healthtracker.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthState(
    val isLoggedIn: Boolean = false,
    val currentUser: User? = null,
    val errorMessage: String? = null,
    val infoMessage: String? = null
)

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AuthRepository

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState

    init {
        val db = HealthTrackerDatabase.getInstance(application)
        repository = AuthRepository(db.userDao())
    }

    fun clearMessages() {
        _authState.value = _authState.value.copy(
            errorMessage = null,
            infoMessage = null
        )
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            val result = repository.registerUser(name, email, password)
            result.onSuccess {
                _authState.value = _authState.value.copy(
                    infoMessage = "Registration successful. You can login now.",
                    errorMessage = null
                )
            }.onFailure {
                _authState.value = _authState.value.copy(
                    errorMessage = it.message ?: "Registration failed",
                    infoMessage = null
                )
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val result = repository.login(email, password)
            result.onSuccess { user ->
                _authState.value = AuthState(
                    isLoggedIn = true,
                    currentUser = user,
                    errorMessage = null,
                    infoMessage = "Welcome, ${user.name}"
                )
            }.onFailure {
                _authState.value = _authState.value.copy(
                    errorMessage = it.message ?: "Login failed",
                    infoMessage = null,
                    isLoggedIn = false,
                    currentUser = null
                )
            }
        }
    }

    fun logout() {
        _authState.value = AuthState()
    }

    fun resetPassword(email: String, newPassword: String) {
        viewModelScope.launch {
            val result = repository.resetPassword(email, newPassword)
            result.onSuccess {
                _authState.value = _authState.value.copy(
                    infoMessage = "Password updated. You can login now.",
                    errorMessage = null
                )
            }.onFailure {
                _authState.value = _authState.value.copy(
                    errorMessage = it.message ?: "Reset failed",
                    infoMessage = null
                )
            }
        }
    }
}
