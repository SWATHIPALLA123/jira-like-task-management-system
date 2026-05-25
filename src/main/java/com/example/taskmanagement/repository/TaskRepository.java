package com.example.taskmanagement.repository;

import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.Project;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository
        extends JpaRepository<Task, Long> {

    Page<Task> findByProject(Project project,
                             Pageable pageable);

    Page<Task> findByAssignedUser(User user,
                                  Pageable pageable);

    Page<Task> findByStatus(TaskStatus status,
                            Pageable pageable);

    Page<Task> findByTitleContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );

    long countByStatus(TaskStatus status);
}