package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.UUID;

public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, UUID> {
    boolean existsByStudentIdAndCourseId(Long studentId, String courseId);
    EnrollmentEntity findByStudentId(Long courseId);
}
