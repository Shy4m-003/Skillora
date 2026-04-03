package com.scrop.evaluation_microservice.repositories;

import com.scrop.evaluation_microservice.entitty.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, UUID> {
    long countByEnrollmentIdAndQuizId(UUID enrollmentId, String quizId);

    List<QuizAttempt> findByEnrollmentIdAndModuleId(UUID enrollmentId, String moduleId);

    List<QuizAttempt> findByEnrollmentId(UUID enrollmentId);

    Optional<QuizAttempt> findTopByEnrollmentIdAndQuizIdOrderByPercentageDesc(
            UUID enrollmentId,
            String quizId
    );

}
