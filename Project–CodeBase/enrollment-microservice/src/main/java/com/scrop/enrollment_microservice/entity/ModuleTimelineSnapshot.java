package com.scrop.enrollment_microservice.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "module_timeline_snapshot")
@Data
public class ModuleTimelineSnapshot {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID enrollmentId;
    private String moduleId;

    private Integer moduleTotalTimelineSeconds;
    private Integer assessmentTimelineSeconds;

    private LocalDateTime createdAt;
}
