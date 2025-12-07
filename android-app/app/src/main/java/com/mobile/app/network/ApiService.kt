package com.mobile.app.network

import com.mobile.app.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // Authentication
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<AuthResponse>>
    
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>
    
    // User
    @GET("users")
    suspend fun getAllUsers(): Response<ApiResponse<List<User>>>
    
    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: Long): Response<ApiResponse<User>>
    
    @GET("users/me")
    suspend fun getCurrentUser(): Response<ApiResponse<User>>
    
    // Posts
    @GET("posts")
    suspend fun getAllPosts(): Response<ApiResponse<List<Post>>>
    
    @GET("posts/published")
    suspend fun getPublishedPosts(): Response<ApiResponse<List<Post>>>
    
    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Long): Response<ApiResponse<Post>>
    
    @GET("posts/user/{userId}")
    suspend fun getUserPosts(@Path("userId") userId: Long): Response<ApiResponse<List<Post>>>
    
    @POST("posts")
    suspend fun createPost(@Body post: Post): Response<ApiResponse<Post>>
    
    @PUT("posts/{id}")
    suspend fun updatePost(@Path("id") id: Long, @Body post: Post): Response<ApiResponse<Post>>
    
    @DELETE("posts/{id}")
    suspend fun deletePost(@Path("id") id: Long): Response<ApiResponse<Void>>
}
