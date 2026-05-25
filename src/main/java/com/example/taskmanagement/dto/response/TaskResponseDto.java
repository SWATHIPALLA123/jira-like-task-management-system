package com.example.taskmanagement.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TaskResponseDto {

    private Long id;

    private String title;

    private String description;

    private String status;

    private String priority;

    private String assignedUser;

    private String projectName;

    private LocalDate dueDate;

    private boolean overdue;

    private LocalDateTime createdAt;
}