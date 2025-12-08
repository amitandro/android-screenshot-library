package com.app.mobile.domain.usecase.task

import com.app.mobile.domain.model.Task
import com.app.mobile.domain.model.TaskStatus
import com.app.mobile.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use case for updating a task's status
 */
class UpdateTaskStatusUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long, status: TaskStatus): Result<Task> {
        if (taskId <= 0) {
            return Result.failure(IllegalArgumentException("Invalid task ID"))
        }
        return taskRepository.updateTaskStatus(taskId, status)
    }
}
