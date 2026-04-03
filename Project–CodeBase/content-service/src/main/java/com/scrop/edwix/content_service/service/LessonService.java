package com.scrop.edwix.content_service.service;


import com.scrop.edwix.content_service.entity.content.LessonEntity;
import com.scrop.edwix.content_service.model.course.LessonDto;
import com.scrop.edwix.content_service.model.patch.course_patch.LessonDeletionDto;
import com.scrop.edwix.content_service.model.patch.course_patch.LessonPatchDto;
import com.scrop.edwix.content_service.model.patch.order_patch.LessonReorderDto;

public interface LessonService {
    String createLesson(LessonDto dto, String tutorId);
    LessonEntity getLesson(String lessonId);
    void updateLesson(String lessonId, LessonPatchDto dto, String tutorId);
    void removeLesson(LessonDeletionDto dto);
    void reorderLessons(LessonReorderDto dto, String tutorId);
}
