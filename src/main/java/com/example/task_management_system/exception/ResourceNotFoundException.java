package com.example.task_management_system.exception;

// Jab requested User ya Task database mein nahi milega
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}