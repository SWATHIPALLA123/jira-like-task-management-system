package com.example.taskmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProjectRequestDto {

    @NotBlank(message = "Project name is required")
    private String name;

    private String description;

    private Long createdBy;
}