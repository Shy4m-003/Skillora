package com.scrop.enrollment_microservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@Table(name = "enrollment_module_structure")
public class EnrollmentModuleStructure {
    @Id
    @GeneratedValue
    private UUID id;
    private UUID enrollmentId;
    private String courseId;
    private String moduleId;
    private Integer sequenceOrder;
    private LocalDateTime createdAt;
}
