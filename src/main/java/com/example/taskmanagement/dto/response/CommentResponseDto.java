package com.example.taskmanagement.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CommentResponseDto {

    private Long id;

    private String commentText;

    private String userName;

    private LocalDateTime createdAt;
}