package com.app.backend.controller;

import com.app.backend.dto.TaskRequest;
import com.app.backend.dto.TaskResponse;
import com.app.backend.model.Task.TaskStatus;
import com.app.backend.model.User;
import com.app.backend.service.TaskService;
import com.app.backend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "Task management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    @PostMapping
    @Operation(summary = "Create a new task")
    public ResponseEntity<TaskResponse> createTask(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody TaskRequest request
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        TaskResponse task = taskService.createTask(user.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @GetMapping
    @Operation(summary = "Get all tasks for current user")
    public ResponseEntity<Page<TaskResponse>> getTasks(
            @AuthenticationPrincipal UserDetails userDetails,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        Page<TaskResponse> tasks = taskService.getUserTasks(user.getId(), pageable);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a specific task")
    public ResponseEntity<TaskResponse> getTask(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        TaskResponse task = taskService.getTask(id, user.getId());
        return ResponseEntity.ok(task);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get tasks by status")
    public ResponseEntity<List<TaskResponse>> getTasksByStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable TaskStatus status
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        List<TaskResponse> tasks = taskService.getTasksByStatus(user.getId(), status);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/overdue")
    @Operation(summary = "Get overdue tasks")
    public ResponseEntity<List<TaskResponse>> getOverdueTasks(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        List<TaskResponse> tasks = taskService.getOverdueTasks(user.getId());
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/stats")
    @Operation(summary = "Get task statistics")
    public ResponseEntity<TaskService.TaskStats> getTaskStats(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        TaskService.TaskStats stats = taskService.getTaskStats(user.getId());
        return ResponseEntity.ok(stats);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a task")
    public ResponseEntity<TaskResponse> updateTask(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        TaskResponse task = taskService.updateTask(id, user.getId(), request);
        return ResponseEntity.ok(task);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update task status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        TaskStatus status = TaskStatus.valueOf(body.get("status"));
        TaskResponse task = taskService.updateTaskStatus(id, user.getId(), status);
        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a task")
    public ResponseEntity<Void> deleteTask(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id
    ) {
        User user = userService.findByUsername(userDetails.getUsername());
        taskService.deleteTask(id, user.getId());
        return ResponseEntity.noContent().build();
    }
}
