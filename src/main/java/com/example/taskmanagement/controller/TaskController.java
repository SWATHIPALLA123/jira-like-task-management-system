package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.request.TaskRequestDto;
import com.example.taskmanagement.dto.response.TaskResponseDto;
import com.example.taskmanagement.enums.TaskStatus;
import com.example.taskmanagement.service.TaskService;
import com.example.taskmanagement.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<ApiResponse<TaskResponseDto>> createTask(
            @Valid @RequestBody TaskRequestDto dto) {

        TaskResponseDto response = taskService.createTask(dto);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Task created successfully", response),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponseDto>> getTaskById(
            @PathVariable Long id) {

        TaskResponseDto task = taskService.getTaskById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Task fetched successfully", task)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponseDto>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDto dto) {

        TaskResponseDto updatedTask =
                taskService.updateTask(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Task updated successfully", updatedTask)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteTask(
            @PathVariable Long id) {

        taskService.deleteTask(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Task deleted successfully", null)
        );
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<ApiResponse<Page<TaskResponseDto>>> getTasksByProject(
            @PathVariable Long projectId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<TaskResponseDto> tasks =
                taskService.getTasksByProject(projectId, page, size);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Tasks fetched successfully", tasks)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<Page<TaskResponseDto>>> getTasksByUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<TaskResponseDto> tasks =
                taskService.getTasksByUser(userId, page, size);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Tasks fetched successfully", tasks)
        );
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<Page<TaskResponseDto>>> getTasksByStatus(
            @PathVariable TaskStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<TaskResponseDto> tasks =
                taskService.getTasksByStatus(status, page, size);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Tasks fetched successfully", tasks)
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<TaskResponseDto>>> searchTasks(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<TaskResponseDto> tasks =
                taskService.searchTasks(keyword, page, size);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Tasks fetched successfully", tasks)
        );
    }
}