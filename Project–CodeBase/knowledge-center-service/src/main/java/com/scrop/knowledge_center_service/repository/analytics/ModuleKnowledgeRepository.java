package com.scrop.knowledge_center_service.repository.analytics;

import com.scrop.knowledge_center_service.entity.analytics.ModuleKnowledgeEntity;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

public interface ModuleKnowledgeRepository extends JpaRepository<ModuleKnowledgeEntity, String> {

    @Modifying
    @Transactional
    @Query("""
    UPDATE ModuleKnowledgeEntity m
    SET m.lessonDurationSeconds = COALESCE(m.lessonDurationSeconds,0) + :delta,
        m.totalDurationSeconds = COALESCE(m.totalDurationSeconds,0) + :delta,
        m.lastUpdated = CURRENT_TIMESTAMP
    WHERE m.moduleId = :moduleId
    """)
    void increment(String moduleId, int delta);

    @Modifying
    @Transactional
    @Query("""
    UPDATE ModuleKnowledgeEntity m
    SET m.lessonDurationSeconds = COALESCE(m.lessonDurationSeconds,0) - :delta,
        m.totalDurationSeconds = GREATEST(COALESCE(m.totalDurationSeconds,0) - :delta,0),
        m.lastUpdated = CURRENT_TIMESTAMP
    WHERE m.moduleId = :moduleId
    """)
    void decrement(String moduleId, int delta);
    @Modifying
    @Transactional
    @Query("""
            UPDATE ModuleKnowledgeEntity m
    SET m.assessmentDurationSeconds = COALESCE(m.assessmentDurationSeconds,0) + :delta,
        m.totalDurationSeconds = COALESCE(m.totalDurationSeconds,0) + :delta,
        m.lastUpdated = CURRENT_TIMESTAMP
    WHERE m.moduleId = :moduleId
    """)
    void incrementAssessmentDuration(String moduleId, int delta);
    @Modifying
    @Transactional
    @Query("""
            UPDATE ModuleKnowledgeEntity m
    SET m.assessmentDurationSeconds = COALESCE(m.assessmentDurationSeconds,0) - :delta,
        m.totalDurationSeconds = COALESCE(m.totalDurationSeconds,0) - :delta,
        m.lastUpdated = CURRENT_TIMESTAMP
    WHERE m.moduleId = :moduleId
    """)
    void decrementAssessmentDuration(String moduleId, int delta);
    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO module_knowledge (module_id, course_id, lesson_duration_seconds, assessment_duration_seconds, total_duration_seconds, last_updated)
        VALUES (:moduleId, :courseId, 0, 0, 0, :ts)
        ON CONFLICT (module_id) DO NOTHING
    """, nativeQuery = true)
    void saveIfAbsent(
            @Param("moduleId") String moduleId,
            @Param("courseId") String courseId,
            @Param("ts") Instant ts
    );

    List<ModuleKnowledgeEntity> findAllByCourseId(String courseId);

    List<ModuleKnowledgeEntity> findByCourseId(String courseId);
}

