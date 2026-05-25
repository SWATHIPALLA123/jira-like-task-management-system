package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.request.ProjectRequestDto;
import com.example.taskmanagement.dto.response.ProjectResponseDto;
import com.example.taskmanagement.entity.Project;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.repository.ProjectRepository;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public ProjectResponseDto createProject(
            ProjectRequestDto dto) {

        User user = userRepository.findById(dto.getCreatedBy())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        Project project = modelMapper.map(dto, Project.class);

        project.setCreatedBy(user);

        Project savedProject =
                projectRepository.save(project);

        return modelMapper.map(
                savedProject,
                ProjectResponseDto.class
        );
    }

    @Override
    public Page<ProjectResponseDto> getAllProjects(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return projectRepository.findAll(pageable)
                .map(project ->
                        modelMapper.map(
                                project,
                                ProjectResponseDto.class
                        ));
    }

    @Override
    public ProjectResponseDto getProjectById(Long id) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        return modelMapper.map(
                project,
                ProjectResponseDto.class
        );
    }

    @Override
    public ProjectResponseDto updateProject(
            Long id,
            ProjectRequestDto dto) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        project.setName(dto.getName());
        project.setDescription(dto.getDescription());

        Project updatedProject =
                projectRepository.save(project);

        return modelMapper.map(
                updatedProject,
                ProjectResponseDto.class
        );
    }

    @Override
    public void deleteProject(Long id) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"));

        projectRepository.delete(project);
    }
}