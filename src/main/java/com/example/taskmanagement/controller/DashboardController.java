package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.response.DashboardResponseDto;
import com.example.taskmanagement.service.DashboardService;
import com.example.taskmanagement.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/metrics")
    public ResponseEntity<ApiResponse<DashboardResponseDto>> getDashboardMetrics() {

        DashboardResponseDto metrics =
                dashboardService.getDashboardMetrics();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Dashboard metrics fetched successfully", metrics)
        );
    }
}