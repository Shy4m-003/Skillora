package com.scrop.knowledge_center_service.repository.analytics;

import com.scrop.knowledge_center_service.entity.analytics.LessonKnowledgeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface LessonKnowledgeRepository extends JpaRepository<LessonKnowledgeEntity, String> {

    @Modifying
    @Transactional
    @Query("""
    UPDATE LessonKnowledgeEntity l
    SET l.streamDurationSeconds = COALESCE(l.streamDurationSeconds,0) + :delta,
        l.totalDurationSeconds = COALESCE(l.totalDurationSeconds,0) + :delta,
        l.lastUpdated = CURRENT_TIMESTAMP
    WHERE l.lessonId = :lessonId
    """)
    void incrementStream(String lessonId, int delta);

    @Modifying
    @Transactional
    @Query("""
    UPDATE LessonKnowledgeEntity l
    SET l.streamDurationSeconds = GREATEST(COALESCE(l.streamDurationSeconds,0) - :delta,0),
        l.totalDurationSeconds = GREATEST(COALESCE(l.totalDurationSeconds,0) - :delta,0),
        l.lastUpdated = CURRENT_TIMESTAMP
    WHERE l.lessonId = :lessonId
    """)
    void decrementStream(String lessonId, int delta);

    @Modifying
    @Transactional
    @Query("""
    UPDATE LessonKnowledgeEntity l
    SET l.assessmentDurationSeconds = COALESCE(l.assessmentDurationSeconds,0) + :delta,
        l.totalDurationSeconds = COALESCE(l.totalDurationSeconds,0) + :delta,
        l.lastUpdated = CURRENT_TIMESTAMP
    WHERE l.lessonId = :lessonId
    """)
    void incrementAssessment(String lessonId, int delta);

    @Modifying
    @Transactional
    @Query("""
    UPDATE LessonKnowledgeEntity l
    SET l.assessmentDurationSeconds = GREATEST(COALESCE(l.assessmentDurationSeconds,0) - :delta,0),
        l.totalDurationSeconds = GREATEST(COALESCE(l.totalDurationSeconds,0) - :delta,0),
        l.lastUpdated = CURRENT_TIMESTAMP
    WHERE l.lessonId = :lessonId
    """)
    void decrementAssessment(String lessonId, int delta);

    Optional<LessonKnowledgeEntity> findByModuleId(String moduleId);

    List<LessonKnowledgeEntity> findAllByModuleId(String moduleId);

    List<LessonKnowledgeEntity> findByCourseId(String courseId);
}
