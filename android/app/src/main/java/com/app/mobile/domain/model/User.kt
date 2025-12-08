package com.app.mobile.domain.model

/**
 * Domain model for User - represents the user entity in the application
 */
data class User(
    val id: Long,
    val username: String,
    val email: String,
    val fullName: String?,
    val profileImageUrl: String?,
    val roles: Set<String>?
)

/**
 * Domain model for authentication result
 */
data class AuthResult(
    val token: String,
    val userId: Long,
    val username: String,
    val email: String,
    val fullName: String?
)
