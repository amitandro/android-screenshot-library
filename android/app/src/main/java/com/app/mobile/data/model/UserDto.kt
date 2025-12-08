package com.app.mobile.data.model

import com.app.mobile.domain.model.AuthResult
import com.app.mobile.domain.model.User
import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object for User from API
 */
data class UserDto(
    @SerializedName("id") val id: Long,
    @SerializedName("username") val username: String,
    @SerializedName("email") val email: String,
    @SerializedName("fullName") val fullName: String?,
    @SerializedName("profileImageUrl") val profileImageUrl: String?,
    @SerializedName("roles") val roles: Set<String>?,
    @SerializedName("createdAt") val createdAt: String?,
    @SerializedName("updatedAt") val updatedAt: String?
) {
    /**
     * Convert DTO to domain model
     */
    fun toDomain(): User = User(
        id = id,
        username = username,
        email = email,
        fullName = fullName,
        profileImageUrl = profileImageUrl,
        roles = roles
    )
}

/**
 * Request DTO for authentication
 */
data class AuthRequestDto(
    @SerializedName("usernameOrEmail") val usernameOrEmail: String,
    @SerializedName("password") val password: String
)

/**
 * Request DTO for registration
 */
data class RegisterRequestDto(
    @SerializedName("username") val username: String,
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("fullName") val fullName: String?
)

/**
 * Response DTO for authentication
 */
data class AuthResponseDto(
    @SerializedName("token") val token: String,
    @SerializedName("tokenType") val tokenType: String,
    @SerializedName("userId") val userId: Long,
    @SerializedName("username") val username: String,
    @SerializedName("email") val email: String,
    @SerializedName("fullName") val fullName: String?
) {
    /**
     * Convert DTO to domain model
     */
    fun toDomain(): AuthResult = AuthResult(
        token = token,
        userId = userId,
        username = username,
        email = email,
        fullName = fullName
    )
}
