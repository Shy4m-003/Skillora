package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.LessonTimeAggregate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface LessonTimeAggregateRepository extends JpaRepository<LessonTimeAggregate, UUID> {
    Optional<LessonTimeAggregate>
    findByEnrollmentIdAndLessonId(UUID enrollmentId, String lessonId);
}
