package com.app.mobile.domain.repository

import com.app.mobile.domain.model.AuthResult
import com.app.mobile.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for authentication operations
 * This defines the contract for auth-related data operations
 */
interface AuthRepository {
    
    /**
     * Flow that emits the current authentication state
     */
    val isLoggedIn: Flow<Boolean>
    
    /**
     * Flow that emits the current JWT token
     */
    val token: Flow<String?>
    
    /**
     * Authenticate user with username/email and password
     */
    suspend fun login(usernameOrEmail: String, password: String): Result<AuthResult>
    
    /**
     * Register a new user
     */
    suspend fun register(
        username: String,
        email: String,
        password: String,
        fullName: String?
    ): Result<User>
    
    /**
     * Get stored JWT token
     */
    suspend fun getToken(): String?
    
    /**
     * Clear authentication data and logout
     */
    suspend fun logout()
}
