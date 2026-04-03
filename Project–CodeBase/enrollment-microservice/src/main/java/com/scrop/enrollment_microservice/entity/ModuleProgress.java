package com.scrop.enrollment_microservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "module_progress",
        uniqueConstraints = @UniqueConstraint(columnNames = {"enrollmentId", "moduleId"}))
@Data
public class ModuleProgress {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID enrollmentId;
    private String moduleId;

    private Boolean isUnlocked;
    private Boolean isCompleted;

    private LocalDateTime unlockedAt;
    private LocalDateTime completedAt;
}
