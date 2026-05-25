package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.request.CommentRequestDto;
import com.example.taskmanagement.dto.response.CommentResponseDto;
import com.example.taskmanagement.service.CommentService;
import com.example.taskmanagement.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/task/{taskId}")
    public ResponseEntity<ApiResponse<CommentResponseDto>> addComment(
            @PathVariable Long taskId,
            @Valid @RequestBody CommentRequestDto dto) {

        CommentResponseDto response =
                commentService.addComment(taskId, dto);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Comment added successfully", response),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<ApiResponse<List<CommentResponseDto>>> getCommentsByTask(
            @PathVariable Long taskId) {

        List<CommentResponseDto> comments =
                commentService.getCommentsByTask(taskId);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Comments fetched successfully", comments)
        );
    }
}