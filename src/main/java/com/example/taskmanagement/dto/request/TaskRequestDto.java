package com.example.taskmanagement.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotBlank(message = "Status is required")
    private String status;

    @NotBlank(message = "Priority is required")
    private String priority;

    @NotNull(message = "Assigned user is required")
    private Long assignedUserId;

    @NotNull(message = "Project id is required")
    private Long projectId;

    @Future(message = "Due date must be future date")
    private LocalDate dueDate;
}