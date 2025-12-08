package com.app.mobile.domain.usecase.auth

import com.app.mobile.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for user logout
 * Encapsulates the business logic for logging out the current user
 */
class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke() {
        authRepository.logout()
    }
}
