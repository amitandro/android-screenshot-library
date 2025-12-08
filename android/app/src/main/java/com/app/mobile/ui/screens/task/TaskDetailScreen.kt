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
import com.app.mobile.domain.model.TaskStatus
import com.app.mobile.ui.components.getStatusColor
import com.app.mobile.ui.components.getStatusIcon
import com.app.mobile.ui.components.getPriorityColor
import com.app.mobile.ui.theme.*

/**
 * Task Detail Screen - View layer in MVVM
 * Displays task details based on ViewModel state
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    taskId: Long,
    onBack: () -> Unit,
    viewModel: TaskViewModel = hiltViewModel()
) {
    // Collect state from ViewModel
    val uiState by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Load task on screen launch
    LaunchedEffect(taskId) {
        viewModel.onEvent(TaskEvent.LoadTask(taskId))
    }

    // Handle navigation on task deletion
    LaunchedEffect(uiState.taskDeleted) {
        if (uiState.taskDeleted) {
            onBack()
        }
    }

    // Delete Confirmation Dialog
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Task") },
            text = { Text("Are you sure you want to delete this task?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        viewModel.onEvent(TaskEvent.DeleteTask(taskId))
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
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            uiState.task != null -> {
                TaskDetailContent(
                    task = uiState.task!!,
                    paddingValues = paddingValues,
                    onStatusChange = { status ->
                        viewModel.onEvent(TaskEvent.UpdateTaskStatus(taskId, status))
                    }
                )
            }
        }
    }
}

@Composable
private fun TaskDetailContent(
    task: com.app.mobile.domain.model.Task,
    paddingValues: PaddingValues,
    onStatusChange: (TaskStatus) -> Unit
) {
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
                imageVector = getStatusIcon(task.status),
                contentDescription = null,
                tint = getStatusColor(task.status)
            )
            Text(
                text = task.status.displayName(),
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
                tint = getPriorityColor(task.priority)
            )
            Text(
                text = "Priority: ${task.priority.displayName()}",
                style = MaterialTheme.typography.bodyLarge
            )
        }

        // Description
        if (!task.description.isNullOrBlank()) {
            HorizontalDivider()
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
        HorizontalDivider()
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            task.dueDate?.let {
                DateInfoRow(icon = Icons.Default.Event, label = "Due", value = it)
            }
            task.createdAt?.let {
                DateInfoRow(icon = Icons.Default.Schedule, label = "Created", value = it)
            }
            task.completedAt?.let {
                DateInfoRow(icon = Icons.Default.Done, label = "Completed", value = it)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (task.status != TaskStatus.COMPLETED) {
                Button(
                    onClick = { onStatusChange(TaskStatus.COMPLETED) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = StatusCompleted)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Complete")
                }
            }
            if (task.status == TaskStatus.PENDING) {
                OutlinedButton(
                    onClick = { onStatusChange(TaskStatus.IN_PROGRESS) },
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

@Composable
private fun DateInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(icon, contentDescription = null)
        Text("$label: $value")
    }
}
