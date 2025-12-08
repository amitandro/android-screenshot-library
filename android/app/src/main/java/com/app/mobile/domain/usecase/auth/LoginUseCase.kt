package com.app.mobile.domain.usecase.auth

import com.app.mobile.domain.model.AuthResult
import com.app.mobile.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for user login
 * Encapsulates the business logic for authenticating a user
 */
class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(usernameOrEmail: String, password: String): Result<AuthResult> {
        // Validate input
        if (usernameOrEmail.isBlank()) {
            return Result.failure(IllegalArgumentException("Username or email cannot be empty"))
        }
        if (password.isBlank()) {
            return Result.failure(IllegalArgumentException("Password cannot be empty"))
        }
        
        return authRepository.login(usernameOrEmail, password)
    }
}
