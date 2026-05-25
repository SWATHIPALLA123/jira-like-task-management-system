package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.request.CommentRequestDto;
import com.example.taskmanagement.dto.response.CommentResponseDto;

import java.util.List;

public interface CommentService {

    CommentResponseDto addComment(
            Long taskId,
            CommentRequestDto dto
    );

    List<CommentResponseDto> getCommentsByTask(
            Long taskId
    );
}