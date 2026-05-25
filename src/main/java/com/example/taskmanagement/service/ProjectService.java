package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.request.ProjectRequestDto;
import com.example.taskmanagement.dto.response.ProjectResponseDto;
import org.springframework.data.domain.Page;

public interface ProjectService {

    ProjectResponseDto createProject(
            ProjectRequestDto dto);

    Page<ProjectResponseDto> getAllProjects(
            int page,
            int size
    );

    ProjectResponseDto getProjectById(Long id);

    ProjectResponseDto updateProject(
            Long id,
            ProjectRequestDto dto
    );

    void deleteProject(Long id);
}