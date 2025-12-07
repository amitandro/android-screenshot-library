package com.mobile.app.model

import com.google.gson.annotations.SerializedName

data class Post(
    @SerializedName("id")
    val id: Long? = null,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("content")
    val content: String,
    
    @SerializedName("authorId")
    val authorId: Long? = null,
    
    @SerializedName("authorName")
    val authorName: String? = null,
    
    @SerializedName("published")
    val published: Boolean? = false,
    
    @SerializedName("createdAt")
    val createdAt: String? = null,
    
    @SerializedName("updatedAt")
    val updatedAt: String? = null
)
