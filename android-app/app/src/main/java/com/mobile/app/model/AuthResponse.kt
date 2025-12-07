package com.mobile.app.model

import com.google.gson.annotations.SerializedName

data class AuthResponse(
    @SerializedName("token")
    val token: String,
    
    @SerializedName("type")
    val type: String,
    
    @SerializedName("userId")
    val userId: Long,
    
    @SerializedName("username")
    val username: String,
    
    @SerializedName("email")
    val email: String,
    
    @SerializedName("role")
    val role: String
)
