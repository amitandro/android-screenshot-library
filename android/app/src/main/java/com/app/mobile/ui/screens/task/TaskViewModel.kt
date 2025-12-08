package com.app.mobile.ui.screens.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.mobile.domain.model.Task
import com.app.mobile.domain.model.TaskPriority
import com.app.mobile.domain.model.TaskStatus
import com.app.mobile.domain.usecase.task.CreateTaskUseCase
import com.app.mobile.domain.usecase.task.DeleteTaskUseCase
import com.app.mobile.domain.usecase.task.GetTaskUseCase
import com.app.mobile.domain.usecase.task.UpdateTaskStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State for task detail/create screens
 */
data class TaskUiState(
    val isLoading: Boolean = false,
    val task: Task? = null,
    val taskCreated: Boolean = false,
    val taskDeleted: Boolean = false,
    val error: String? = null
)

/**
 * Sealed class representing task screen events
 */
sealed class TaskEvent {
    data class LoadTask(val taskId: Long) : TaskEvent()
    data class CreateTask(
        val title: String,
        val description: String?,
        val priority: TaskPriority
    ) : TaskEvent()
    data class UpdateTaskStatus(val taskId: Long, val status: TaskStatus) : TaskEvent()
    data class DeleteTask(val taskId: Long) : TaskEvent()
    object ClearError : TaskEvent()
}

/**
 * ViewModel for task detail and create screens
 * Follows MVVM pattern with unidirectional data flow
 */
@HiltViewModel
class TaskViewModel @Inject constructor(
    private val getTaskUseCase: GetTaskUseCase,
    private val createTaskUseCase: CreateTaskUseCase,
    private val updateTaskStatusUseCase: UpdateTaskStatusUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    /**
     * Handle task screen events
     */
    fun onEvent(event: TaskEvent) {
        when (event) {
            is TaskEvent.LoadTask -> loadTask(event.taskId)
            is TaskEvent.CreateTask -> createTask(event.title, event.description, event.priority)
            is TaskEvent.UpdateTaskStatus -> updateTaskStatus(event.taskId, event.status)
            is TaskEvent.DeleteTask -> deleteTask(event.taskId)
            is TaskEvent.ClearError -> clearError()
        }
    }

    private fun loadTask(taskId: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            getTaskUseCase(taskId)
                .onSuccess { task ->
                    _uiState.update { it.copy(isLoading = false, task = task) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, error = error.message)
                    }
                }
        }
    }

    private fun createTask(
        title: String,
        description: String?,
        priority: TaskPriority
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            createTaskUseCase(title, description, priority)
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false, taskCreated = true) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, error = error.message)
                    }
                }
        }
    }

    private fun updateTaskStatus(taskId: Long, status: TaskStatus) {
        viewModelScope.launch {
            updateTaskStatusUseCase(taskId, status)
                .onSuccess { task ->
                    _uiState.update { it.copy(task = task) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(error = error.message) }
                }
        }
    }

    private fun deleteTask(taskId: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            deleteTaskUseCase(taskId)
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false, taskDeleted = true) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, error = error.message)
                    }
                }
        }
    }

    private fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
