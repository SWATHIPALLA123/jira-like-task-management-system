package com.example.taskmanagement.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProjectResponseDto {

    private Long id;

    private String name;

    private String description;

    private String createdBy;

    private LocalDateTime createdAt;
}