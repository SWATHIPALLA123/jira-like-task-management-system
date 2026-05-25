package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.request.TaskRequestDto;
import com.example.taskmanagement.dto.response.TaskResponseDto;
import com.example.taskmanagement.enums.TaskStatus;
import org.springframework.data.domain.Page;

public interface TaskService {

    TaskResponseDto createTask(TaskRequestDto dto);

    TaskResponseDto getTaskById(Long id);

    TaskResponseDto updateTask(Long id,
                               TaskRequestDto dto);

    void deleteTask(Long id);

    Page<TaskResponseDto> getTasksByProject(
            Long projectId,
            int page,
            int size
    );

    Page<TaskResponseDto> getTasksByUser(
            Long userId,
            int page,
            int size
    );

    Page<TaskResponseDto> getTasksByStatus(
            TaskStatus status,
            int page,
            int size
    );

    Page<TaskResponseDto> searchTasks(
            String keyword,
            int page,
            int size
    );
}