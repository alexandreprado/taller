package com.ducatti.rickandmortydemo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle("", ""))
    val uiState = _uiState.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UiState.Idle("", ""),
    )

    fun setUsername(username: String) {
        val state = _uiState.value
        _uiState.value = when (state) {
            is UiState.Idle -> state.copy(username = username)
            is UiState.Loading -> state.copy(username = username)
            is UiState.Error -> state.copy(username = username)
            is UiState.Success -> state
        }
    }

    fun setPassword(password: String) {
        val state = _uiState.value
        _uiState.value = when (state) {
            is UiState.Idle -> state.copy(password = password)
            is UiState.Loading -> state.copy(password = password)
            is UiState.Error -> state.copy(password = password)
            is UiState.Success -> state
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading(username, password)
            if (validateCredentials(username, password)) {
                _uiState.value = UiState.Success
            } else {
                _uiState.value = UiState.Error(
                    username = username,
                    password = password,
                    errorMessage = "Username or password is incorrect!",
                )
            }
        }
    }

    private suspend fun validateCredentials(username: String, password: String): Boolean {
        delay(2_000)
        return if (username.isEmpty() || password.isEmpty()) {
            false
        } else if (username != USERNAME || password != PASSWORD) {
            false
        } else {
            true
        }
    }

    sealed class UiState(open val username: String, open val password: String) {
        data class Idle(
            override val username: String,
            override val password: String,
        ) : UiState(username, password)

        data class Loading(
            override val username: String,
            override val password: String,
        ) : UiState(username, password)

        data class Error(
            override val username: String,
            override val password: String,
            val errorMessage: String,
        ) : UiState(username, password)

        data object Success : UiState("", "")
    }
}

private const val USERNAME = "test"
private const val PASSWORD = "1234"
