package com.example.task_management_system.dto;

import java.util.List;

public class TaskPageResponse {

    private List<TaskResponse> tasks;
    private int currentPage;
    private long totalRecords;
    private int totalPages;
    private int pageSize;

    public TaskPageResponse() {}

    public TaskPageResponse(List<TaskResponse> tasks, int currentPage,
                            long totalRecords, int totalPages, int pageSize) {
        this.tasks = tasks;
        this.currentPage = currentPage;
        this.totalRecords = totalRecords;
        this.totalPages = totalPages;
        this.pageSize = pageSize;
    }

    public List<TaskResponse> getTasks() {
        return tasks;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public long getTotalRecords() {
        return totalRecords;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getPageSize() {
        return pageSize;
    }
}