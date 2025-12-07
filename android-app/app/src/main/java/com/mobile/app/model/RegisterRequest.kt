package com.mobile.app.model

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    @SerializedName("username")
    val username: String,
    
    @SerializedName("email")
    val email: String,
    
    @SerializedName("password")
    val password: String,
    
    @SerializedName("fullName")
    val fullName: String?,
    
    @SerializedName("phoneNumber")
    val phoneNumber: String?
)
