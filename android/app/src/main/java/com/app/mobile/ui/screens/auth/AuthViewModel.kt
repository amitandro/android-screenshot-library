package com.app.mobile.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.mobile.domain.usecase.auth.LoginUseCase
import com.app.mobile.domain.usecase.auth.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State for authentication screens
 */
data class AuthUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val registerSuccess: Boolean = false,
    val error: String? = null
)

/**
 * Sealed class representing authentication events
 */
sealed class AuthEvent {
    data class Login(val usernameOrEmail: String, val password: String) : AuthEvent()
    data class Register(
        val username: String,
        val email: String,
        val password: String,
        val fullName: String?
    ) : AuthEvent()
    object ClearError : AuthEvent()
}

/**
 * ViewModel for authentication screens
 * Follows MVVM pattern with unidirectional data flow
 */
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    /**
     * Handle authentication events
     */
    fun onEvent(event: AuthEvent) {
        when (event) {
            is AuthEvent.Login -> login(event.usernameOrEmail, event.password)
            is AuthEvent.Register -> register(event.username, event.email, event.password, event.fullName)
            is AuthEvent.ClearError -> clearError()
        }
    }

    private fun login(usernameOrEmail: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            loginUseCase(usernameOrEmail, password)
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false, isLoggedIn = true) }
                }
                .onFailure { error ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            error = error.message ?: "Login failed"
                        )
                    }
                }
        }
    }

    private fun register(
        username: String,
        email: String,
        password: String,
        fullName: String?
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            registerUseCase(username, email, password, fullName)
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false, registerSuccess = true) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = error.message ?: "Registration failed"
                        )
                    }
                }
        }
    }

    private fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
