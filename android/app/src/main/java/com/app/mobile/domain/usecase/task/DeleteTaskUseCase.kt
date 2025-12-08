package com.app.mobile.domain.usecase.task

import com.app.mobile.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use case for deleting a task
 */
class DeleteTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long): Result<Unit> {
        if (taskId <= 0) {
            return Result.failure(IllegalArgumentException("Invalid task ID"))
        }
        return taskRepository.deleteTask(taskId)
    }
}
