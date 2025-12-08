package com.app.mobile.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.mobile.domain.model.Task
import com.app.mobile.domain.model.TaskStats
import com.app.mobile.domain.model.TaskStatus
import com.app.mobile.domain.usecase.task.GetTaskStatsUseCase
import com.app.mobile.domain.usecase.task.GetTasksUseCase
import com.app.mobile.domain.usecase.task.UpdateTaskStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State for home screen
 */
data class HomeUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val tasks: List<Task> = emptyList(),
    val stats: TaskStats? = null,
    val error: String? = null
)

/**
 * Sealed class representing home screen events
 */
sealed class HomeEvent {
    object LoadTasks : HomeEvent()
    object RefreshTasks : HomeEvent()
    object LoadStats : HomeEvent()
    data class UpdateTaskStatus(val taskId: Long, val status: TaskStatus) : HomeEvent()
    object ClearError : HomeEvent()
}

/**
 * ViewModel for home screen
 * Follows MVVM pattern with unidirectional data flow
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val getTaskStatsUseCase: GetTaskStatsUseCase,
    private val updateTaskStatusUseCase: UpdateTaskStatusUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    /**
     * Handle home screen events
     */
    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadTasks -> loadTasks()
            is HomeEvent.RefreshTasks -> refreshTasks()
            is HomeEvent.LoadStats -> loadStats()
            is HomeEvent.UpdateTaskStatus -> updateTaskStatus(event.taskId, event.status)
            is HomeEvent.ClearError -> clearError()
        }
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            // Load tasks and stats in parallel
            launch { loadTasks() }
            launch { loadStats() }
        }
    }

    private fun loadTasks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = _uiState.value.tasks.isEmpty()) }
            
            getTasksUseCase()
                .onSuccess { tasks ->
                    _uiState.update { it.copy(isLoading = false, tasks = tasks) }
                }
                .onFailure { error ->
                    _uiState.update { 
                        it.copy(isLoading = false, error = error.message)
                    }
                }
        }
    }

    private fun refreshTasks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshing = true) }
            
            getTasksUseCase()
                .onSuccess { tasks ->
                    _uiState.update { it.copy(isRefreshing = false, tasks = tasks) }
                }
                .onFailure { error ->
                    _uiState.update { 
                        it.copy(isRefreshing = false, error = error.message)
                    }
                }
            
            loadStats()
        }
    }

    private fun loadStats() {
        viewModelScope.launch {
            getTaskStatsUseCase()
                .onSuccess { stats ->
                    _uiState.update { it.copy(stats = stats) }
                }
        }
    }

    private fun updateTaskStatus(taskId: Long, status: TaskStatus) {
        viewModelScope.launch {
            updateTaskStatusUseCase(taskId, status)
                .onSuccess {
                    // Refresh data after successful update
                    loadTasks()
                    loadStats()
                }
                .onFailure { error ->
                    _uiState.update { it.copy(error = error.message) }
                }
        }
    }

    private fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
