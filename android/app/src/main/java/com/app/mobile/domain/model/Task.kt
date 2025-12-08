package com.app.mobile.domain.model

/**
 * Domain model for Task - represents a task entity in the application
 */
data class Task(
    val id: Long,
    val title: String,
    val description: String?,
    val status: TaskStatus,
    val priority: TaskPriority,
    val dueDate: String?,
    val createdAt: String?,
    val updatedAt: String?,
    val completedAt: String?,
    val userId: Long
)

enum class TaskStatus {
    PENDING, IN_PROGRESS, COMPLETED, CANCELLED;
    
    fun displayName(): String = name.replace("_", " ")
}

enum class TaskPriority {
    LOW, MEDIUM, HIGH, URGENT;
    
    fun displayName(): String = name.lowercase().replaceFirstChar { it.uppercase() }
}

/**
 * Domain model for task statistics
 */
data class TaskStats(
    val pending: Long,
    val inProgress: Long,
    val completed: Long,
    val cancelled: Long
) {
    val total: Long get() = pending + inProgress + completed + cancelled
}
