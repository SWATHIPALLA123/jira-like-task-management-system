package com.example.taskmanagement.audit;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.LocalDateTime;

public class AuditListener {

    @PrePersist
    public void prePersist(Object object) {

        System.out.println(
                "Entity Created At : "
                        + LocalDateTime.now()
        );
    }

    @PreUpdate
    public void preUpdate(Object object) {

        System.out.println(
                "Entity Updated At : "
                        + LocalDateTime.now()
        );
    }
}