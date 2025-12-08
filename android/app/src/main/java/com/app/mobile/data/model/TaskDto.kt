package com.app.mobile.data.model

import com.app.mobile.domain.model.Task
import com.app.mobile.domain.model.TaskPriority
import com.app.mobile.domain.model.TaskStats
import com.app.mobile.domain.model.TaskStatus
import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object for Task from API
 */
data class TaskDto(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("status") val status: String,
    @SerializedName("priority") val priority: String,
    @SerializedName("dueDate") val dueDate: String?,
    @SerializedName("createdAt") val createdAt: String?,
    @SerializedName("updatedAt") val updatedAt: String?,
    @SerializedName("completedAt") val completedAt: String?,
    @SerializedName("userId") val userId: Long
) {
    /**
     * Convert DTO to domain model
     */
    fun toDomain(): Task = Task(
        id = id,
        title = title,
        description = description,
        status = TaskStatus.valueOf(status),
        priority = TaskPriority.valueOf(priority),
        dueDate = dueDate,
        createdAt = createdAt,
        updatedAt = updatedAt,
        completedAt = completedAt,
        userId = userId
    )
}

/**
 * Request DTO for creating/updating tasks
 */
data class TaskRequestDto(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("status") val status: String? = null,
    @SerializedName("priority") val priority: String? = null,
    @SerializedName("dueDate") val dueDate: String? = null
)

/**
 * Response DTO for task statistics
 */
data class TaskStatsDto(
    @SerializedName("pending") val pending: Long,
    @SerializedName("inProgress") val inProgress: Long,
    @SerializedName("completed") val completed: Long,
    @SerializedName("cancelled") val cancelled: Long
) {
    /**
     * Convert DTO to domain model
     */
    fun toDomain(): TaskStats = TaskStats(
        pending = pending,
        inProgress = inProgress,
        completed = completed,
        cancelled = cancelled
    )
}

/**
 * Generic paginated response DTO
 */
data class PagedResponseDto<T>(
    @SerializedName("content") val content: List<T>,
    @SerializedName("totalElements") val totalElements: Long,
    @SerializedName("totalPages") val totalPages: Int,
    @SerializedName("number") val number: Int,
    @SerializedName("size") val size: Int
)
