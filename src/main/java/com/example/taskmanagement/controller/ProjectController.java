package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.request.ProjectRequestDto;
import com.example.taskmanagement.dto.response.ProjectResponseDto;
import com.example.taskmanagement.service.ProjectService;
import com.example.taskmanagement.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectResponseDto>> createProject(
            @Valid @RequestBody ProjectRequestDto dto) {

        ProjectResponseDto response = projectService.createProject(dto);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Project created successfully", response),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProjectResponseDto>>> getAllProjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<ProjectResponseDto> projects =
                projectService.getAllProjects(page, size);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Projects fetched successfully", projects)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> getProjectById(
            @PathVariable Long id) {

        ProjectResponseDto project = projectService.getProjectById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Project fetched successfully", project)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> updateProject(
            @PathVariable Long id,
            @Valid @RequestBody ProjectRequestDto dto) {

        ProjectResponseDto updated =
                projectService.updateProject(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Project updated successfully", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProject(
            @PathVariable Long id) {

        projectService.deleteProject(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Project deleted successfully", null)
        );
    }
}