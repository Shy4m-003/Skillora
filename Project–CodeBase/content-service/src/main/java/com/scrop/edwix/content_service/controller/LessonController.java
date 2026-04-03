package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.entity.content.LessonEntity;
import com.scrop.edwix.content_service.model.course.LessonDto;
import com.scrop.edwix.content_service.model.patch.course_patch.LessonPatchDto;
import com.scrop.edwix.content_service.model.patch.order_patch.LessonReorderDto;
import com.scrop.edwix.content_service.service.LessonService;
import com.scrop.edwix.content_service.service.content_impl.LessonServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/lessons")
public class LessonController {

    @Autowired
    private LessonServiceImpl lessonService;

    @PostMapping("/post/bulk/{tutorId}")
    public ResponseEntity<List<String>> createLessons(
            @PathVariable String tutorId,
            @RequestBody List<LessonDto> lessons
    ) {
        List<String> lessonIds = lessons.stream()
                .map(dto -> lessonService.createLesson(dto, tutorId))
                .toList();
        return new ResponseEntity<>(lessonIds, HttpStatus.OK);
    }

    @PatchMapping("/patch/{lessonId}/{tutorId}")
    public ResponseEntity<Void> updateLesson(
            @PathVariable String lessonId,
            @PathVariable String tutorId,
            @RequestBody LessonPatchDto dto
    ) {
        lessonService.updateLesson(lessonId, dto, tutorId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PutMapping("/{courseId}/modules/{moduleId}/lessons/reorder")
    public void reorderLessons(
            @PathVariable String courseId,
            @PathVariable String moduleId,
            @RequestBody List<String> lessonIds,
            @RequestHeader("tutorId") String tutorId) {

        LessonReorderDto dto = new LessonReorderDto();
        dto.setCourseId(courseId);
        dto.setModuleId(moduleId);
        dto.setLessonIds(lessonIds);

        lessonService.reorderLessons(dto, tutorId);
    }
    @GetMapping("/{lessonId}")
    public ResponseEntity<LessonEntity> getLesson(@PathVariable String lessonId){
        LessonEntity entity;
        entity = lessonService.getLesson(lessonId);
        return ResponseEntity.ok(entity);
    }
}

