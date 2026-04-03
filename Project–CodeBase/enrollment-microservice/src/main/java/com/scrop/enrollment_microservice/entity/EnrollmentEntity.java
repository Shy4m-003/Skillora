package com.scrop.enrollment_microservice.entity;


import com.scrop.enrollment_microservice.enums.EnrollmentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


import java.time.LocalDateTime;

import java.util.UUID;

@Data
@Entity
@Table(name = "enrollment_info")
public class EnrollmentEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private Long studentId;
    private String courseId;

    private EnrollmentStatus status;

    private Integer courseTotalTimelineSeconds;
    private Double expectedDailySeconds;
    private LocalDateTime courseStartDate;
    private LocalDateTime courseDeadline;
    private LocalDateTime actualCompletionDate;
    private LocalDateTime adaptiveTimeLine;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
