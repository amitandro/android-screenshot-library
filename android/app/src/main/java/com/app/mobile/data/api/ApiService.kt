package com.app.mobile.data.api

import com.app.mobile.data.model.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Retrofit API service interface
 * Defines all API endpoints for the application
 */
interface ApiService {

    // ==================== Auth endpoints ====================
    
    @POST("auth/login")
    suspend fun login(@Body request: AuthRequestDto): Response<AuthResponseDto>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequestDto): Response<UserDto>

    // ==================== User endpoints ====================
    
    @GET("users/me")
    suspend fun getCurrentUser(): Response<UserDto>

    @PATCH("users/me")
    suspend fun updateProfile(@Body updates: Map<String, String>): Response<UserDto>

    // ==================== Task endpoints ====================
    
    @GET("tasks")
    suspend fun getTasks(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<PagedResponseDto<TaskDto>>

    @GET("tasks/{id}")
    suspend fun getTask(@Path("id") id: Long): Response<TaskDto>

    @GET("tasks/status/{status}")
    suspend fun getTasksByStatus(@Path("status") status: String): Response<List<TaskDto>>

    @GET("tasks/overdue")
    suspend fun getOverdueTasks(): Response<List<TaskDto>>

    @GET("tasks/stats")
    suspend fun getTaskStats(): Response<TaskStatsDto>

    @POST("tasks")
    suspend fun createTask(@Body request: TaskRequestDto): Response<TaskDto>

    @PUT("tasks/{id}")
    suspend fun updateTask(
        @Path("id") id: Long,
        @Body request: TaskRequestDto
    ): Response<TaskDto>

    @PATCH("tasks/{id}/status")
    suspend fun updateTaskStatus(
        @Path("id") id: Long,
        @Body status: Map<String, String>
    ): Response<TaskDto>

    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: Long): Response<Unit>
}
