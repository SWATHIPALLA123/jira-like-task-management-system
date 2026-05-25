package com.example.taskmanagement.entity;

import com.example.taskmanagement.enums.TaskPriority;
import com.example.taskmanagement.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    private LocalDate dueDate;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "assigned_user_id")
    private User assignedUser;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @OneToMany(
            mappedBy = "task",
            cascade = CascadeType.ALL
    )
    private List<TaskComment> comments;

    @OneToMany(
            mappedBy = "task",
            cascade = CascadeType.ALL
    )
    private List<TaskActivity> activities;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}