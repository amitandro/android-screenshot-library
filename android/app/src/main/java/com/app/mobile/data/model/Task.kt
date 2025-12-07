package com.app.mobile.data.model

import com.google.gson.annotations.SerializedName

data class Task(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("status") val status: TaskStatus,
    @SerializedName("priority") val priority: TaskPriority,
    @SerializedName("dueDate") val dueDate: String?,
    @SerializedName("createdAt") val createdAt: String?,
    @SerializedName("updatedAt") val updatedAt: String?,
    @SerializedName("completedAt") val completedAt: String?,
    @SerializedName("userId") val userId: Long
)

enum class TaskStatus {
    PENDING, IN_PROGRESS, COMPLETED, CANCELLED
}

enum class TaskPriority {
    LOW, MEDIUM, HIGH, URGENT
}

data class TaskRequest(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("status") val status: TaskStatus? = null,
    @SerializedName("priority") val priority: TaskPriority? = null,
    @SerializedName("dueDate") val dueDate: String? = null
)

data class TaskStats(
    @SerializedName("pending") val pending: Long,
    @SerializedName("inProgress") val inProgress: Long,
    @SerializedName("completed") val completed: Long,
    @SerializedName("cancelled") val cancelled: Long
) {
    val total: Long get() = pending + inProgress + completed + cancelled
}

data class PagedResponse<T>(
    @SerializedName("content") val content: List<T>,
    @SerializedName("totalElements") val totalElements: Long,
    @SerializedName("totalPages") val totalPages: Int,
    @SerializedName("number") val number: Int,
    @SerializedName("size") val size: Int
)
