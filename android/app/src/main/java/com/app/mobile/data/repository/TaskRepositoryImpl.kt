package com.app.mobile.data.repository

import com.app.mobile.data.api.ApiService
import com.app.mobile.data.model.TaskRequestDto
import com.app.mobile.domain.model.Task
import com.app.mobile.domain.model.TaskPriority
import com.app.mobile.domain.model.TaskStats
import com.app.mobile.domain.model.TaskStatus
import com.app.mobile.domain.repository.TaskRepository
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of TaskRepository
 * Handles task-related data operations using API
 */
@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : TaskRepository {

    override suspend fun getTasks(page: Int, size: Int): Result<List<Task>> {
        return try {
            val response = apiService.getTasks(page, size)
            if (response.isSuccessful && response.body() != null) {
                val tasks = response.body()!!.content.map { it.toDomain() }
                Result.success(tasks)
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to fetch tasks"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTask(id: Long): Result<Task> {
        return try {
            val response = apiService.getTask(id)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.toDomain())
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to fetch task"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTasksByStatus(status: TaskStatus): Result<List<Task>> {
        return try {
            val response = apiService.getTasksByStatus(status.name)
            if (response.isSuccessful && response.body() != null) {
                val tasks = response.body()!!.map { it.toDomain() }
                Result.success(tasks)
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to fetch tasks"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTaskStats(): Result<TaskStats> {
        return try {
            val response = apiService.getTaskStats()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.toDomain())
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to fetch stats"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createTask(
        title: String,
        description: String?,
        priority: TaskPriority
    ): Result<Task> {
        return try {
            val request = TaskRequestDto(
                title = title,
                description = description,
                priority = priority.name
            )
            val response = apiService.createTask(request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.toDomain())
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to create task"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateTask(
        id: Long,
        title: String?,
        description: String?,
        status: TaskStatus?,
        priority: TaskPriority?
    ): Result<Task> {
        return try {
            val request = TaskRequestDto(
                title = title ?: "",
                description = description,
                status = status?.name,
                priority = priority?.name
            )
            val response = apiService.updateTask(id, request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.toDomain())
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to update task"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateTaskStatus(id: Long, status: TaskStatus): Result<Task> {
        return try {
            val response = apiService.updateTaskStatus(id, mapOf("status" to status.name))
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.toDomain())
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to update status"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTask(id: Long): Result<Unit> {
        return try {
            val response = apiService.deleteTask(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Failed to delete task"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
