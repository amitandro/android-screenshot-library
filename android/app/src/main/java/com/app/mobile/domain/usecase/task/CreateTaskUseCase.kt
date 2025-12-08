package com.app.mobile.domain.usecase.task

import com.app.mobile.domain.model.Task
import com.app.mobile.domain.model.TaskPriority
import com.app.mobile.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use case for creating a new task
 */
class CreateTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(
        title: String,
        description: String?,
        priority: TaskPriority = TaskPriority.MEDIUM
    ): Result<Task> {
        // Validate input
        if (title.isBlank()) {
            return Result.failure(IllegalArgumentException("Title cannot be empty"))
        }
        if (title.length > 200) {
            return Result.failure(IllegalArgumentException("Title must be less than 200 characters"))
        }
        if (description != null && description.length > 1000) {
            return Result.failure(IllegalArgumentException("Description must be less than 1000 characters"))
        }
        
        return taskRepository.createTask(title, description, priority)
    }
}
