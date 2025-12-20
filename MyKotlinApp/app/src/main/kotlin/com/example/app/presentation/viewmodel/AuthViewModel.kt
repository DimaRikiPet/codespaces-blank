package com.example.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.data.models.User
import com.example.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    sealed class AuthEvent {
        object RegistrationSuccess : AuthEvent()
        data class RegistrationError(val message: String) : AuthEvent()
        data class LoginSuccess(val user: User) : AuthEvent()
        data class LoginError(val message: String) : AuthEvent()
    }

    private val _authEvent = Channel<AuthEvent>()
    val authEvent = _authEvent.receiveAsFlow()

    fun register(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            viewModelScope.launch {
                _authEvent.send(AuthEvent.RegistrationError("Username and password cannot be empty"))
            }
            return
        }

        viewModelScope.launch {
            val result = userRepository.registerUser(User(username = username, passwordHash = password))
            if (result.isSuccess) {
                _authEvent.send(AuthEvent.RegistrationSuccess)
            } else {
                _authEvent.send(AuthEvent.RegistrationError(result.exceptionOrNull()?.message ?: "Registration failed"))
            }
        }
    }

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            viewModelScope.launch {
                _authEvent.send(AuthEvent.LoginError("Username and password cannot be empty"))
            }
            return
        }

        viewModelScope.launch {
            val result = userRepository.login(username, password)
            if (result.isSuccess) {
                _authEvent.send(AuthEvent.LoginSuccess(result.getOrThrow()))
            } else {
                _authEvent.send(AuthEvent.LoginError(result.exceptionOrNull()?.message ?: "Login failed"))
            }
        }
    }
}
