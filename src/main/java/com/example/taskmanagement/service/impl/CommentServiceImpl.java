package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.request.CommentRequestDto;
import com.example.taskmanagement.dto.response.CommentResponseDto;
import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.TaskComment;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.repository.TaskCommentRepository;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final TaskCommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public CommentResponseDto addComment(
            Long taskId,
            CommentRequestDto dto) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        TaskComment comment = new TaskComment();

        comment.setCommentText(dto.getCommentText());
        comment.setTask(task);
        comment.setUser(user);

        TaskComment savedComment =
                commentRepository.save(comment);

        return modelMapper.map(
                savedComment,
                CommentResponseDto.class
        );
    }

    @Override
    public List<CommentResponseDto> getCommentsByTask(
            Long taskId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        return commentRepository.findByTask(task)
                .stream()
                .map(comment ->
                        modelMapper.map(
                                comment,
                                CommentResponseDto.class
                        ))
                .collect(Collectors.toList());
    }
}