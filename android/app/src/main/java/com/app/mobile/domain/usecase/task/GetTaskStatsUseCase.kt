package com.app.mobile.domain.usecase.task

import com.app.mobile.domain.model.TaskStats
import com.app.mobile.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use case for getting task statistics
 */
class GetTaskStatsUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(): Result<TaskStats> {
        return taskRepository.getTaskStats()
    }
}
