package com.app.mobile.domain.repository

import com.app.mobile.domain.model.Task
import com.app.mobile.domain.model.TaskPriority
import com.app.mobile.domain.model.TaskStats
import com.app.mobile.domain.model.TaskStatus

/**
 * Repository interface for task operations
 * This defines the contract for task-related data operations
 */
interface TaskRepository {
    
    /**
     * Get paginated list of tasks
     */
    suspend fun getTasks(page: Int = 0, size: Int = 20): Result<List<Task>>
    
    /**
     * Get a specific task by ID
     */
    suspend fun getTask(id: Long): Result<Task>
    
    /**
     * Get tasks filtered by status
     */
    suspend fun getTasksByStatus(status: TaskStatus): Result<List<Task>>
    
    /**
     * Get task statistics
     */
    suspend fun getTaskStats(): Result<TaskStats>
    
    /**
     * Create a new task
     */
    suspend fun createTask(
        title: String,
        description: String?,
        priority: TaskPriority
    ): Result<Task>
    
    /**
     * Update an existing task
     */
    suspend fun updateTask(
        id: Long,
        title: String?,
        description: String?,
        status: TaskStatus?,
        priority: TaskPriority?
    ): Result<Task>
    
    /**
     * Update only the status of a task
     */
    suspend fun updateTaskStatus(id: Long, status: TaskStatus): Result<Task>
    
    /**
     * Delete a task
     */
    suspend fun deleteTask(id: Long): Result<Unit>
}
