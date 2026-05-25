package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.request.TaskRequestDto;
import com.example.taskmanagement.dto.response.TaskResponseDto;
import com.example.taskmanagement.entity.Project;
import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.enums.TaskPriority;
import com.example.taskmanagement.enums.TaskStatus;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.repository.ProjectRepository;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final ModelMapper modelMapper;

    @Override
    public TaskResponseDto createTask(TaskRequestDto dto) {

        User user = userRepository.findById(
                dto.getAssignedUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        Project project = projectRepository.findById(
                dto.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        Task task = modelMapper.map(dto, Task.class);

        task.setAssignedUser(user);
        task.setProject(project);

        task.setStatus(
                TaskStatus.valueOf(dto.getStatus()));

        task.setPriority(
                TaskPriority.valueOf(dto.getPriority()));

        Task savedTask = taskRepository.save(task);

        return modelMapper.map(
                savedTask,
                TaskResponseDto.class
        );
    }

    @Override
    public TaskResponseDto getTaskById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        return modelMapper.map(
                task,
                TaskResponseDto.class
        );
    }

    @Override
    public TaskResponseDto updateTask(
            Long id,
            TaskRequestDto dto) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(
                TaskStatus.valueOf(dto.getStatus()));
        task.setPriority(
                TaskPriority.valueOf(dto.getPriority()));
        task.setDueDate(dto.getDueDate());

        Task updatedTask = taskRepository.save(task);

        return modelMapper.map(
                updatedTask,
                TaskResponseDto.class
        );
    }

    @Override
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        taskRepository.delete(task);
    }

    @Override
    public Page<TaskResponseDto> getTasksByProject(
            Long projectId,
            int page,
            int size) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        Pageable pageable =
                PageRequest.of(page, size);

        return taskRepository.findByProject(project, pageable)
                .map(task ->
                        modelMapper.map(
                                task,
                                TaskResponseDto.class
                        ));
    }

    @Override
    public Page<TaskResponseDto> getTasksByUser(
            Long userId,
            int page,
            int size) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        Pageable pageable =
                PageRequest.of(page, size);

        return taskRepository.findByAssignedUser(user, pageable)
                .map(task ->
                        modelMapper.map(
                                task,
                                TaskResponseDto.class
                        ));
    }

    @Override
    public Page<TaskResponseDto> getTasksByStatus(
            TaskStatus status,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return taskRepository.findByStatus(status, pageable)
                .map(task ->
                        modelMapper.map(
                                task,
                                TaskResponseDto.class
                        ));
    }

    @Override
    public Page<TaskResponseDto> searchTasks(
            String keyword,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return taskRepository
                .findByTitleContainingIgnoreCase(
                        keyword,
                        pageable
                )
                .map(task ->
                        modelMapper.map(
                                task,
                                TaskResponseDto.class
                        ));
    }
}