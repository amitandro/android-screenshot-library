package com.app.mobile.domain.usecase.task

import com.app.mobile.domain.model.Task
import com.app.mobile.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use case for getting a specific task by ID
 */
class GetTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long): Result<Task> {
        if (taskId <= 0) {
            return Result.failure(IllegalArgumentException("Invalid task ID"))
        }
        return taskRepository.getTask(taskId)
    }
}
