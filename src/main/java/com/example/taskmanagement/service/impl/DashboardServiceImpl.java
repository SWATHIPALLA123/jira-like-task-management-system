package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.response.DashboardResponseDto;
import com.example.taskmanagement.enums.TaskStatus;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl
        implements DashboardService {

    private final TaskRepository taskRepository;

    @Override
    public DashboardResponseDto getDashboardMetrics() {

        DashboardResponseDto dto =
                new DashboardResponseDto();

        long totalTasks =
                taskRepository.count();

        long completedTasks =
                taskRepository.countByStatus(
                        TaskStatus.DONE);

        long pendingTasks =
                taskRepository.countByStatus(
                        TaskStatus.IN_PROGRESS);

        dto.setTotalTasks(totalTasks);
        dto.setCompletedTasks(completedTasks);
        dto.setPendingTasks(pendingTasks);
        dto.setOverdueTasks(0);

        if (totalTasks > 0) {

            double progress =
                    ((double) completedTasks / totalTasks) * 100;

            dto.setProjectProgress(progress);
        }

        return dto;
    }
}