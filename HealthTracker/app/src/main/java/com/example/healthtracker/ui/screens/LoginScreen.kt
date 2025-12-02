package com.example.healthtracker.ui.screens

import android.util.Patterns
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions        // ✅ CORRECT place for KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType          // ✅ from ui.text.input
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.example.healthtracker.AuthViewModel


@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onGoToRegister: () -> Unit,
    onGoToForgot: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    val state by viewModel.authState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Login")

        Spacer(modifier = Modifier.height(16.dp))

        // -------- Email field with basic validation --------
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                emailError = null       // clear error as user types
            },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            isError = emailError != null,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )
        if (emailError != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = emailError!!,
                color = androidx.compose.material3.MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // -------- Password field (hidden) --------
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = null
            },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            isError = passwordError != null,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = PasswordVisualTransformation()
        )
        if (passwordError != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = passwordError!!,
                color = androidx.compose.material3.MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.clearMessages()

                val trimmedEmail = email.trim()
                var hasError = false

                // ✅ Email validation
                if (trimmedEmail.isEmpty()) {
                    emailError = "Email is required"
                    hasError = true
                } else if (!Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
                    emailError = "Please enter a valid email address"
                    hasError = true
                }

                // ✅ Simple password rule (optional, adjust as you like)
                if (password.isEmpty()) {
                    passwordError = "Password is required"
                    hasError = true
                } else if (password.length < 6) {
                    passwordError = "Password must be at least 6 characters"
                    hasError = true
                }

                if (!hasError) {
                    // Only attempt login if validation passes
                    viewModel.login(trimmedEmail, password)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(onClick = onGoToRegister) {
            Text("Don't have an account? Register")
        }

        TextButton(onClick = onGoToForgot) {
            Text("Forgot password?")
        }

        Spacer(modifier = Modifier.height(8.dp))

        state.errorMessage?.let {
            Text(text = "Error: $it")
        }
        state.infoMessage?.let {
            Text(text = it)
        }
    }
}
