package com.ducatti.rickandmortydemo.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

const val LoginScreenRoute = "login"

/**
 * Description:
 * Create a simple Android application with a login screen.
 * The login screen should accept a username and password. Upon entering valid credentials,
 * the user should be redirected to a welcome screen. Ensure that the login process is secure
 * and follows best practices.
 * Requirements:
 * Create a layout for the login screen with EditText fields for username and password, and a login button.
 * Implement validation to ensure that both username and password fields are not empty.
 *
 *
 * Implement a secure authentication mechanism to verify the username and password.
 * You can use hardcoded credentials for simplicity.
 * After successful authentication, navigate the user to a welcome screen displaying a welcome message.
 */
@Composable
fun LoginScreen(navController: NavController, viewModel: LoginViewModel = hiltViewModel()) {
    val state = viewModel.uiState.collectAsStateWithLifecycle().value
    LaunchedEffect(state) {
        if (state is LoginViewModel.UiState.Success) {
            navController.navigate(WelcomeScreenRoute)
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.LightGray),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            if (state is LoginViewModel.UiState.Error) {
                ErrorMessage(state.errorMessage)
            }
            when (state) {
                is LoginViewModel.UiState.Idle -> LoginContent(
                    username = state.username,
                    password = state.password,
                    isError = false,
                    setUsername = viewModel::setUsername,
                    setPassword = viewModel::setPassword,
                    onLogin = viewModel::login,
                )

                is LoginViewModel.UiState.Loading -> LoginContent(
                    username = state.username,
                    password = state.password,
                    isError = false,
                    setUsername = viewModel::setUsername,
                    setPassword = viewModel::setPassword,
                    onLogin = viewModel::login,
                )

                is LoginViewModel.UiState.Error -> LoginContent(
                    username = state.username,
                    password = state.password,
                    isError = true,
                    setUsername = viewModel::setUsername,
                    setPassword = viewModel::setPassword,
                    onLogin = viewModel::login,
                )

                is LoginViewModel.UiState.Success -> Unit
            }

            if (state is LoginViewModel.UiState.Loading) {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
private fun LoginContent(
    username: String,
    password: String,
    isError: Boolean,
    setUsername: (String) -> Unit,
    setPassword: (String) -> Unit,
    onLogin: (String, String) -> Unit,
) {
    OutlinedTextField(
        value = username,
        modifier = Modifier.fillMaxWidth(),
        label = {
            Text("Username")
        },
        isError = isError,
        onValueChange = setUsername,
    )
    OutlinedTextField(
        value = password,
        modifier = Modifier.fillMaxWidth(),
        label = {
            Text("Password")
        },
        isError = isError,
        onValueChange = setPassword,
    )
    Button(
        onClick = { onLogin(username, password) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(text = "Login")
    }
}

@Composable
private fun ErrorMessage(errorMessage: String) {
    Text(text = errorMessage)
}

@Preview
@Composable
private fun LoginScreenPreview() {
    val navController = rememberNavController()
    LoginScreen(navController)
}
