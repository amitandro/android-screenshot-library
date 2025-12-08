package com.app.mobile.domain.usecase.task

import com.app.mobile.domain.model.Task
import com.app.mobile.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use case for getting the list of tasks
 */
class GetTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(page: Int = 0, size: Int = 20): Result<List<Task>> {
        return taskRepository.getTasks(page, size)
    }
}
