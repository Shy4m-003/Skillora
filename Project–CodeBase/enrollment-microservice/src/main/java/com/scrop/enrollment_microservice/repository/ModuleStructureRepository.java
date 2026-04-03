package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.EnrollmentModuleStructure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ModuleStructureRepository extends JpaRepository<EnrollmentModuleStructure, UUID> {
    Optional<EnrollmentModuleStructure> findFirstByEnrollmentIdOrderBySequenceOrderAsc(UUID enrollmentId);

    Optional<EnrollmentModuleStructure> findByEnrollmentIdAndModuleId(UUID enrollmentId, String moduleId);

    Optional<EnrollmentModuleStructure>
    findFirstByEnrollmentIdAndSequenceOrderGreaterThanOrderBySequenceOrderAsc(
            UUID enrollmentId,
            Integer sequenceOrder);
}
