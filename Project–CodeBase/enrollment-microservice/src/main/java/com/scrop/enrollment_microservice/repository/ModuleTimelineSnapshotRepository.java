package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.ModuleTimelineSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ModuleTimelineSnapshotRepository extends JpaRepository<ModuleTimelineSnapshot, UUID> {
}
