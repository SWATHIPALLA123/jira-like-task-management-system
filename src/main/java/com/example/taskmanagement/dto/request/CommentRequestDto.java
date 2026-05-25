package com.example.taskmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentRequestDto {

    @NotBlank(message = "Comment is required")
    private String commentText;

    @NotNull(message = "User id is required")
    private Long userId;
}