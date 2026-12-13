package com.example.task_management_system.controller;

import com.example.task_management_system.dto.TaskPageResponse;
import com.example.task_management_system.dto.TaskRequest;
import com.example.task_management_system.dto.TaskResponse;
import com.example.task_management_system.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Create Task API
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskRequest request,
            Authentication authentication) {

        TaskResponse response = taskService.createTask(
                request,
                authentication.getName()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get All Tasks with Pagination and Filter
    @GetMapping
    public ResponseEntity<TaskPageResponse> getAllTasks(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "desc") String sort,
            Authentication authentication) {

        TaskPageResponse response = taskService.getAllTasks(
                page,
                limit,
                status,
                sort,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    // Get Single Task API
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(
            @PathVariable Long id,
            Authentication authentication) {

        TaskResponse response = taskService.getTask(
                id,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    // Update Task API
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request,
            Authentication authentication) {

        TaskResponse response = taskService.updateTask(
                id,
                request,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    // Delete Task API
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id,
            Authentication authentication) {

        taskService.deleteTask(
                id,
                authentication.getName()
        );

        return ResponseEntity.noContent().build();
    }
}