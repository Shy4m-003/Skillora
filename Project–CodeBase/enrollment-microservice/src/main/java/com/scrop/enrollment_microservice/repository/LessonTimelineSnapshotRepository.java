package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.LessonTimelineSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LessonTimelineSnapshotRepository extends JpaRepository<LessonTimelineSnapshot, UUID> {
}
