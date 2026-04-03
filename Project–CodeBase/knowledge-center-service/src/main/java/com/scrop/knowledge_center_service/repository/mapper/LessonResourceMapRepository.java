package com.scrop.knowledge_center_service.repository.mapper;

import com.scrop.knowledge_center_service.entity.mapping.LessonResourceMapEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface LessonResourceMapRepository extends JpaRepository<LessonResourceMapEntity, UUID> {
    @Query("SELECT COALESCE(MAX(m.displayOrder), 0) FROM LessonResourceMapEntity m WHERE m.lessonId = :lessonId")
    Integer findMaxOrderByLessonId(String lessonId);


}
