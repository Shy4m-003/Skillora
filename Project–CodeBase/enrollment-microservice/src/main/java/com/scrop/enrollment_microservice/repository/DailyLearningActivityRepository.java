package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.DailyLearningActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface DailyLearningActivityRepository extends JpaRepository<DailyLearningActivity, UUID> {
    Optional<DailyLearningActivity>
    findByEnrollmentIdAndActivityDate(UUID enrollmentId, LocalDate activityDate);

    @Query("""
        SELECT COALESCE(SUM(d.totalStreamSeconds),0)
        FROM DailyLearningActivity d
        WHERE d.enrollmentId = :enrollmentId
    """)
    Long sumTotalStream(UUID enrollmentId);

    @Query("""
        SELECT COUNT(d)
        FROM DailyLearningActivity d
        WHERE d.enrollmentId = :enrollmentId
        AND d.totalStreamSeconds > 0
    """)
    Long countActiveDays(UUID enrollmentId);
}
