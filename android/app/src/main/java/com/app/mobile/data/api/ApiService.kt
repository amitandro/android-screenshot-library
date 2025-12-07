package com.app.mobile.data.api

import com.app.mobile.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Auth endpoints
    @POST("auth/login")
    suspend fun login(@Body request: AuthRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<User>

    // User endpoints
    @GET("users/me")
    suspend fun getCurrentUser(): Response<User>

    @PATCH("users/me")
    suspend fun updateProfile(@Body updates: Map<String, String>): Response<User>

    // Task endpoints
    @GET("tasks")
    suspend fun getTasks(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<PagedResponse<Task>>

    @GET("tasks/{id}")
    suspend fun getTask(@Path("id") id: Long): Response<Task>

    @GET("tasks/status/{status}")
    suspend fun getTasksByStatus(@Path("status") status: TaskStatus): Response<List<Task>>

    @GET("tasks/overdue")
    suspend fun getOverdueTasks(): Response<List<Task>>

    @GET("tasks/stats")
    suspend fun getTaskStats(): Response<TaskStats>

    @POST("tasks")
    suspend fun createTask(@Body request: TaskRequest): Response<Task>

    @PUT("tasks/{id}")
    suspend fun updateTask(
        @Path("id") id: Long,
        @Body request: TaskRequest
    ): Response<Task>

    @PATCH("tasks/{id}/status")
    suspend fun updateTaskStatus(
        @Path("id") id: Long,
        @Body status: Map<String, String>
    ): Response<Task>

    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: Long): Response<Unit>
}
