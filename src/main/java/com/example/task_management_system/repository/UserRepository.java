package com.example.task_management_system.repository;

import com.example.task_management_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// User table ke database operations
public interface UserRepository extends JpaRepository<User, Long> {

    // Email se user find karna (login ke liye)
    Optional<User> findByEmail(String email);

    // Check karna ki email already registered hai ya nahi
    boolean existsByEmail(String email);
}