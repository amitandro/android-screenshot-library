package com.app.mobile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.mobile.domain.usecase.auth.GetAuthStateUseCase
import com.app.mobile.domain.usecase.auth.LogoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Main ViewModel for the application
 * Manages global app state like authentication
 */
@HiltViewModel
class MainViewModel @Inject constructor(
    getAuthStateUseCase: GetAuthStateUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    /**
     * StateFlow that emits the current authentication state
     * Uses stateIn to convert Flow to StateFlow with initial value
     */
    val isLoggedIn: StateFlow<Boolean> = getAuthStateUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    /**
     * Logout the current user
     */
    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
        }
    }
}
