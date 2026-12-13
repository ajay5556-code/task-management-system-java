package com.example.task_management_system.repository;

import com.example.task_management_system.entity.Task;
import com.example.task_management_system.enums.TaskStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Task table ke database operations
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Sirf logged-in user ke tasks
    Page<Task> findAllByUser_Id(Long userId, Pageable pageable);

    // Logged-in user ke tasks with status filter
    Page<Task> findAllByUser_IdAndStatus(
            Long userId,
            TaskStatus status,
            Pageable pageable
    );

    // Task ID aur User ID dono check karna
    Optional<Task> findByIdAndUser_Id(Long id, Long userId);
}