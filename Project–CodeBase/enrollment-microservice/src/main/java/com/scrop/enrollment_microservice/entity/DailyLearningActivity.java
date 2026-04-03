package com.scrop.enrollment_microservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "daily_learning_activity")
@Data
public class DailyLearningActivity {
    @Id
    @GeneratedValue
    private UUID id;
    private UUID enrollmentId;
    private LocalDate activityDate;
    private Long totalStreamSeconds;
    private Integer totalSessions;
    private LocalDateTime updatedAt;
}
