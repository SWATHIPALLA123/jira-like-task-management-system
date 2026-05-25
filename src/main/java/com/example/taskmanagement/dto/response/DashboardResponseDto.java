package com.example.taskmanagement.dto.response;

import lombok.Data;

@Data
public class DashboardResponseDto {

    private long totalTasks;

    private long completedTasks;

    private long pendingTasks;

    private long overdueTasks;

    private double projectProgress;
}