package com.mobile.app.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id")
    val id: Long,
    
    @SerializedName("username")
    val username: String,
    
    @SerializedName("email")
    val email: String,
    
    @SerializedName("fullName")
    val fullName: String?,
    
    @SerializedName("phoneNumber")
    val phoneNumber: String?,
    
    @SerializedName("role")
    val role: String,
    
    @SerializedName("active")
    val active: Boolean,
    
    @SerializedName("createdAt")
    val createdAt: String
)
