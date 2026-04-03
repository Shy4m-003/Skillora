package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.ModuleProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ModuleProgressRepository extends JpaRepository<ModuleProgress, UUID> {

    Optional<ModuleProgress> findByEnrollmentIdAndModuleId(UUID enrollmentId, String moduleId);
}
