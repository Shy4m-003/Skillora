package com.scrop.knowledge_center_service.repository.analytics;

import com.scrop.knowledge_center_service.entity.analytics.CourseKnowledgeEntity;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

public interface CourseKnowledgeRepository extends JpaRepository<CourseKnowledgeEntity, String> {

    @Modifying
    @Transactional
    @Query("""
    UPDATE CourseKnowledgeEntity c
    SET c.totalDurationSeconds = COALESCE(c.totalDurationSeconds,0) + :delta,
        c.lastUpdated = CURRENT_TIMESTAMP
    WHERE c.courseId = :courseId
    """)
    void increment(String courseId, int delta);

    @Modifying
    @Transactional
    @Query("""
    UPDATE CourseKnowledgeEntity c
    SET c.totalDurationSeconds = GREATEST(COALESCE(c.totalDurationSeconds,0) - :delta,0),
        c.lastUpdated = CURRENT_TIMESTAMP
    WHERE c.courseId = :courseId
    """)
    void decrement(String courseId, int delta);

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO course_knowledge (course_id, module_duration_seconds, last_updated)
        VALUES (:courseId, :duration, :ts)
        ON CONFLICT (course_id) DO NOTHING
    """, nativeQuery = true)
    void saveIfAbsent(
            @Param("courseId") String courseId,
            @Param("duration") int duration,
            @Param("ts") Instant ts
    );
}

