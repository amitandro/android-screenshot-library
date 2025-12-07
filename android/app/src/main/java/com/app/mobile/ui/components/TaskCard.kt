package com.app.mobile.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.app.mobile.data.model.Task
import com.app.mobile.data.model.TaskPriority
import com.app.mobile.data.model.TaskStatus
import com.app.mobile.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskCard(
    task: Task,
    onClick: () -> Unit,
    onStatusChange: (TaskStatus) -> Unit
) {
    var showStatusMenu by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    PriorityIndicator(priority = task.priority)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Box {
                    AssistChip(
                        onClick = { showStatusMenu = true },
                        label = { Text(task.status.name.replace("_", " ")) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = getStatusColor(task.status).copy(alpha = 0.1f),
                            labelColor = getStatusColor(task.status)
                        )
                    )
                    DropdownMenu(
                        expanded = showStatusMenu,
                        onDismissRequest = { showStatusMenu = false }
                    ) {
                        TaskStatus.values().forEach { status ->
                            DropdownMenuItem(
                                text = { Text(status.name.replace("_", " ")) },
                                onClick = {
                                    showStatusMenu = false
                                    onStatusChange(status)
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = when (status) {
                                            TaskStatus.PENDING -> Icons.Default.HourglassEmpty
                                            TaskStatus.IN_PROGRESS -> Icons.Default.PlayCircle
                                            TaskStatus.COMPLETED -> Icons.Default.CheckCircle
                                            TaskStatus.CANCELLED -> Icons.Default.Cancel
                                        },
                                        contentDescription = null,
                                        tint = getStatusColor(status)
                                    )
                                }
                            )
                        }
                    }
                }
            }

            if (!task.description.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            if (task.dueDate != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Schedule,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = task.dueDate,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun PriorityIndicator(priority: TaskPriority) {
    val color = when (priority) {
        TaskPriority.LOW -> PriorityLow
        TaskPriority.MEDIUM -> PriorityMedium
        TaskPriority.HIGH -> PriorityHigh
        TaskPriority.URGENT -> PriorityUrgent
    }

    Icon(
        imageVector = when (priority) {
            TaskPriority.LOW -> Icons.Default.KeyboardArrowDown
            TaskPriority.MEDIUM -> Icons.Default.Remove
            TaskPriority.HIGH -> Icons.Default.KeyboardArrowUp
            TaskPriority.URGENT -> Icons.Default.PriorityHigh
        },
        contentDescription = priority.name,
        tint = color,
        modifier = Modifier.size(24.dp)
    )
}

fun getStatusColor(status: TaskStatus): Color {
    return when (status) {
        TaskStatus.PENDING -> StatusPending
        TaskStatus.IN_PROGRESS -> StatusInProgress
        TaskStatus.COMPLETED -> StatusCompleted
        TaskStatus.CANCELLED -> StatusCancelled
    }
}
