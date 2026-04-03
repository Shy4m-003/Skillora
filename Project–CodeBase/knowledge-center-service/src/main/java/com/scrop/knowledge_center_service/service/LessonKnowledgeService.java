package com.scrop.knowledge_center_service.service;

import com.scrop.knowledge_center_service.model.patch.LessonMapDeleteDto;
import com.scrop.knowledge_center_service.model.content_mapping.LessonMappingDto;

import java.util.UUID;


public interface LessonKnowledgeService {
    void attachResource(LessonMappingDto dto);
    void removeResource(LessonMapDeleteDto dto,String tutorId);
    Integer getLessonDuration(String lessonId);
    void attachAssessment(String lessonId, UUID assessmentId);
    void cleanupAssessment(String assessmentId);
    void deleteLesson(String lessonId);
}
