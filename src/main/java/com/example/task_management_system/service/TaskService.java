package com.example.task_management_system.service;

import com.example.task_management_system.dto.TaskPageResponse;
import com.example.task_management_system.dto.TaskRequest;
import com.example.task_management_system.dto.TaskResponse;
import com.example.task_management_system.entity.Task;
import com.example.task_management_system.entity.User;
import com.example.task_management_system.enums.TaskStatus;
import com.example.task_management_system.exception.ResourceNotFoundException;
import com.example.task_management_system.repository.TaskRepository;
import com.example.task_management_system.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(
            TaskRepository taskRepository,
            UserRepository userRepository) {

        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // Create Task
    public TaskResponse createTask(TaskRequest request, String email) {

        User user = getUserByEmail(email);

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(
                request.getStatus() != null
                        ? request.getStatus()
                        : TaskStatus.PENDING
        );

        task.setUser(user);

        Task savedTask = taskRepository.save(task);

        return convertToResponse(savedTask);
    }

    // Get Single Task
    public TaskResponse getTask(Long taskId, String email) {

        User user = getUserByEmail(email);

        Task task = taskRepository
                .findByIdAndUser_Id(taskId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found"));

        return convertToResponse(task);
    }

    // Get All Tasks with Pagination, Sorting and Status Filter
    public TaskPageResponse getAllTasks(
            int page,
            int limit,
            String status,
            String sort,
            String email) {

        if (page < 1) {
            throw new IllegalArgumentException(
                    "Page must be greater than or equal to 1");
        }

        if (limit < 1 || limit > 100) {
            throw new IllegalArgumentException(
                    "Limit must be between 1 and 100");
        }

        if (sort == null ||
                (!sort.equalsIgnoreCase("asc")
                        && !sort.equalsIgnoreCase("desc"))) {

            throw new IllegalArgumentException(
                    "Sort must be asc or desc");
        }

        User user = getUserByEmail(email);

        // Sorting by createdAt
        Sort.Direction direction =
                sort.equalsIgnoreCase("asc")
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC;

        // API page starts from 1, Spring page starts from 0
        Pageable pageable = PageRequest.of(
                page - 1,
                limit,
                Sort.by(direction, "createdAt")
        );

        Page<Task> taskPage;

        // Status filter
        if (status != null && !status.isBlank()) {

            TaskStatus taskStatus;

            try {
                taskStatus = TaskStatus.valueOf(
                        status.trim().toUpperCase()
                );
            } catch (IllegalArgumentException exception) {
                throw new IllegalArgumentException(
                        "Invalid status. Use PENDING, IN_PROGRESS or COMPLETED");
            }

            taskPage = taskRepository.findAllByUser_IdAndStatus(
                    user.getId(),
                    taskStatus,
                    pageable
            );

        } else {

            taskPage = taskRepository.findAllByUser_Id(
                    user.getId(),
                    pageable
            );
        }

        List<TaskResponse> tasks = taskPage
                .getContent()
                .stream()
                .map(this::convertToResponse)
                .toList();

        return new TaskPageResponse(
                tasks,
                page,
                taskPage.getTotalElements(),
                taskPage.getTotalPages(),
                limit
        );
    }

    // Update Task
    public TaskResponse updateTask(
            Long taskId,
            TaskRequest request,
            String email) {

        User user = getUserByEmail(email);

        Task task = taskRepository
                .findByIdAndUser_Id(taskId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        Task updatedTask = taskRepository.save(task);

        return convertToResponse(updatedTask);
    }

    // Delete Task
    public void deleteTask(Long taskId, String email) {

        User user = getUserByEmail(email);

        Task task = taskRepository
                .findByIdAndUser_Id(taskId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found"));

        taskRepository.delete(task);
    }

    // Find User by Email
    private User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }

    // Convert Entity into DTO
    private TaskResponse convertToResponse(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}