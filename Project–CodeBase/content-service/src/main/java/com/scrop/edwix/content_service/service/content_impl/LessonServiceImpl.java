package com.scrop.edwix.content_service.service.content_impl;

import com.scrop.edwix.content_service.converter.LessonConverter;
import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.entity.content.LessonEntity;
import com.scrop.edwix.content_service.entity.content.ModuleEntity;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.exceptions.UnauthorizedActionException;
import com.scrop.edwix.content_service.model.course.LessonDto;
import com.scrop.edwix.content_service.model.patch.course_patch.LessonDeletionDto;
import com.scrop.edwix.content_service.model.patch.course_patch.LessonPatchDto;
import com.scrop.edwix.content_service.model.patch.order_patch.LessonReorderDto;
import com.scrop.edwix.content_service.repository.CourseRepository;
import com.scrop.edwix.content_service.repository.LessonRepository;
import com.scrop.edwix.content_service.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class LessonServiceImpl implements LessonService {

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private LessonConverter lessonConverter;

    @Override
    public String createLesson(LessonDto dto, String tutorId) {

        CourseEntity course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!course.getTutorId().equals(tutorId)) {
            throw new UnauthorizedActionException("Not your course");
        }


        ModuleEntity module = course.getModules().stream()
                .filter(m -> m.getModuleId().equals(dto.getModuleId()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        LessonEntity lesson = lessonConverter.toEntity(dto);
        LessonEntity savedLesson = lessonRepository.save(lesson);

        if (module.getLessonIds() == null) {
            module.setLessonIds(new ArrayList<>());
        }

        module.getLessonIds().add(savedLesson.getId());
        courseRepository.save(course);

        return savedLesson.getId();
    }

    @Override
    public LessonEntity getLesson(String lessonId) {
        return lessonRepository.findById(lessonId).orElseThrow(() -> new ResourceNotFoundException("Lesson not Found"));
    }

    @Override
    public void updateLesson(String lessonId, LessonPatchDto dto, String tutorId) {

        LessonEntity lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        CourseEntity course = courseRepository.findById(lesson.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!course.getTutorId().equals(tutorId)) {
            throw new UnauthorizedActionException("Not your course");
        }

        lessonConverter.applyPatch(lesson, dto);
        lessonRepository.save(lesson);
    }
    @Transactional
    @Override
    public void removeLesson(LessonDeletionDto dto) {

        LessonEntity lesson = lessonRepository.findById(dto.getLessonId())
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        CourseEntity course = courseRepository.findById(lesson.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!course.getTutorId().equals(dto.getTutorId())) {
            throw new UnauthorizedActionException("Not your course");
        }

        if (!lesson.getCourseId().equals(course.getCourseId())) {
            throw new IllegalStateException("Lesson not part of this course");
        }

        ModuleEntity module = course.getModules().stream()
                .filter(m -> m.getModuleId().equals(dto.getModuleId()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        List<String> lessonIds = module.getLessonIds();
        if (lessonIds == null || lessonIds.isEmpty()) {
            throw new ResourceNotFoundException("No lessons in module");
        }

        int index = lessonIds.indexOf(dto.getLessonId());
        if (index == -1) {
            throw new ResourceNotFoundException("Lesson not in module");
        }

        lessonIds.remove(index); // auto shifts order
        courseRepository.save(course);
        courseRepository.save(course);
        lessonRepository.deleteById(dto.getLessonId());
    }
    @Transactional
    @Override
    public void reorderLessons(LessonReorderDto dto, String tutorId) {

        CourseEntity course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!course.getTutorId().equals(tutorId)) {
            throw new UnauthorizedActionException("Not your course");
        }

        ModuleEntity module = course.getModules().stream()
                .filter(m -> m.getModuleId().equals(dto.getModuleId()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        List<String> existing = module.getLessonIds();
        if (existing == null) {
            throw new ResourceNotFoundException("No lessons in module");
        }

        // Validate size
        if (dto.getLessonIds().size() != existing.size()) {
            throw new IllegalArgumentException("Lesson count mismatch");
        }

        // Validate all lessons exist
        Set<String> existingSet = new HashSet<>(existing);
        for (String id : dto.getLessonIds()) {
            if (!existingSet.contains(id)) {
                throw new ResourceNotFoundException("Lesson not found: " + id);
            }
        }

        // Replace order
        module.setLessonIds(dto.getLessonIds());

        courseRepository.save(course);
    }
}
