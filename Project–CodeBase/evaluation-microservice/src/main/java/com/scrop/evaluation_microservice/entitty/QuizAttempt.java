package com.scrop.evaluation_microservice.entitty;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "quiz_attempts")
@Data
public class QuizAttempt {


    @Id
    @GeneratedValue
    private UUID id;

    private UUID enrollmentId;

    private String quizId;
    private String moduleId;

    private Integer attemptNumber;

    private Integer obtainedMarks;
    private Integer totalMarks;
    private Double percentage;

    private Boolean passed;

    private LocalDateTime attemptedAt;
}
