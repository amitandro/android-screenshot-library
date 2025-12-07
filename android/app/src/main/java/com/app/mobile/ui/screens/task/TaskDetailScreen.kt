package com.app.mobile.ui.screens.task

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.app.mobile.data.model.TaskStatus
import com.app.mobile.ui.components.getStatusColor
import com.app.mobile.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    taskId: Long,
    onBack: () -> Unit,
    viewModel: TaskViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(taskId) {
        viewModel.loadTask(taskId)
    }

    LaunchedEffect(uiState.taskDeleted) {
        if (uiState.taskDeleted) {
            onBack()
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Task") },
            text = { Text("Are you sure you want to delete this task?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        viewModel.deleteTask(taskId)
                    }
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Task Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (uiState.task != null) {
            val task = uiState.task!!

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Title
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.headlineSmall
                )

                // Status
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = when (task.status) {
                            TaskStatus.PENDING -> Icons.Default.HourglassEmpty
                            TaskStatus.IN_PROGRESS -> Icons.Default.PlayCircle
                            TaskStatus.COMPLETED -> Icons.Default.CheckCircle
                            TaskStatus.CANCELLED -> Icons.Default.Cancel
                        },
                        contentDescription = null,
                        tint = getStatusColor(task.status)
                    )
                    Text(
                        text = task.status.name.replace("_", " "),
                        style = MaterialTheme.typography.bodyLarge,
                        color = getStatusColor(task.status)
                    )
                }

                // Priority
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Default.Flag,
                        contentDescription = null,
                        tint = when (task.priority) {
                            com.app.mobile.data.model.TaskPriority.LOW -> PriorityLow
                            com.app.mobile.data.model.TaskPriority.MEDIUM -> PriorityMedium
                            com.app.mobile.data.model.TaskPriority.HIGH -> PriorityHigh
                            com.app.mobile.data.model.TaskPriority.URGENT -> PriorityUrgent
                        }
                    )
                    Text(
                        text = "Priority: ${task.priority.name}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                // Description
                if (!task.description.isNullOrBlank()) {
                    Divider()
                    Column {
                        Text(
                            text = "Description",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = task.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Dates
                Divider()
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (task.dueDate != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Event, contentDescription = null)
                            Text("Due: ${task.dueDate}")
                        }
                    }
                    task.createdAt?.let {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Schedule, contentDescription = null)
                            Text("Created: $it")
                        }
                    }
                    task.completedAt?.let {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Done, contentDescription = null)
                            Text("Completed: $it")
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Status Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (task.status != TaskStatus.COMPLETED) {
                        Button(
                            onClick = { viewModel.updateTaskStatus(taskId, TaskStatus.COMPLETED) },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = StatusCompleted
                            )
                        ) {
                            Icon(Icons.Default.Check, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Complete")
                        }
                    }
                    if (task.status == TaskStatus.PENDING) {
                        OutlinedButton(
                            onClick = { viewModel.updateTaskStatus(taskId, TaskStatus.IN_PROGRESS) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Start")
                        }
                    }
                }
            }
        }
    }
}
