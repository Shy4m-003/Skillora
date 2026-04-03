package com.scrop.knowledge_center_service.service.impl;

import com.scrop.knowledge_center_service.entity.analytics.CourseKnowledgeEntity;
import com.scrop.knowledge_center_service.entity.analytics.LessonKnowledgeEntity;
import com.scrop.knowledge_center_service.entity.analytics.ModuleKnowledgeEntity;
import com.scrop.knowledge_center_service.exceptions.ResourceNotFoundException;
import com.scrop.knowledge_center_service.repository.analytics.CourseKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.LessonKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.ModuleKnowledgeRepository;
import com.scrop.knowledge_center_service.service.CourseKnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseKnowledgeServiceImpl implements CourseKnowledgeService {
    @Autowired
    private ModuleKnowledgeRepository moduleKnowledgeRepository;
    @Autowired
    private CourseKnowledgeRepository courseKnowledgeRepository;
    @Autowired
    private LessonKnowledgeRepository lessonKnowledgeRepository;
    @Override
    public void deleteCourse(String courseId) {
        CourseKnowledgeEntity course = courseKnowledgeRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        List<ModuleKnowledgeEntity> modules = moduleKnowledgeRepository.findAllByCourseId(courseId);
        for (ModuleKnowledgeEntity module : modules) {
            deleteModule(module.getModuleId());
        }
        courseKnowledgeRepository.delete(course);
    }

    public void deleteModule(String moduleId) {
        ModuleKnowledgeEntity module = moduleKnowledgeRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        List<LessonKnowledgeEntity> lessons = lessonKnowledgeRepository.findAllByModuleId(moduleId);

        for (LessonKnowledgeEntity lesson : lessons) {
            lessonKnowledgeRepository.delete(lesson);
        }
        moduleKnowledgeRepository.delete(module);
    }
}
