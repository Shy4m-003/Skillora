package com.scrop.knowledge_center_service.service.impl;

import com.scrop.knowledge_center_service.entity.analytics.CourseKnowledgeEntity;
import com.scrop.knowledge_center_service.entity.analytics.LessonKnowledgeEntity;
import com.scrop.knowledge_center_service.entity.analytics.ModuleKnowledgeEntity;
import com.scrop.knowledge_center_service.model.timelines.CourseTimelineResponse;
import com.scrop.knowledge_center_service.model.timelines.LessonTimelineResponse;
import com.scrop.knowledge_center_service.model.timelines.ModuleTimelineResponse;
import com.scrop.knowledge_center_service.repository.analytics.CourseKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.LessonKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.ModuleKnowledgeRepository;
import com.scrop.knowledge_center_service.service.TimeLineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TimeLineServiceImpl implements TimeLineService {

    private final CourseKnowledgeRepository courseRepo;
    private final ModuleKnowledgeRepository moduleRepo;
    private final LessonKnowledgeRepository lessonRepo;

    @Override
    public CourseTimelineResponse getCourseTimeline(String courseId) {
        CourseKnowledgeEntity course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        List<ModuleKnowledgeEntity> modules =
                moduleRepo.findByCourseId(courseId);

        List<LessonKnowledgeEntity> lessons =
                lessonRepo.findByCourseId(courseId);

        Map<String, List<LessonKnowledgeEntity>> lessonMap =
                lessons.stream().collect(Collectors.groupingBy(LessonKnowledgeEntity::getModuleId));

        List<ModuleTimelineResponse> moduleResponses = modules.stream()
                .map(module -> {
                    List<LessonTimelineResponse> lessonResponses =
                            lessonMap.getOrDefault(module.getModuleId(), List.of())
                                    .stream()
                                    .map(this::mapLesson)
                                    .toList();

                    return mapModule(module, lessonResponses);
                })
                .toList();

        return mapCourse(course, moduleResponses);
    }

    private CourseTimelineResponse mapCourse(CourseKnowledgeEntity course, List<ModuleTimelineResponse> moduleResponses) {
        CourseTimelineResponse response = new CourseTimelineResponse();

        response.setCourseId(course.getCourseId());
        response.setTotalDurationSeconds(course.getTotalDurationSeconds());
        response.setGeneratedAt(Instant.now()); // snapshot generation time

        response.setModules(moduleResponses);

        return response;

    }

    private ModuleTimelineResponse mapModule(ModuleKnowledgeEntity module, List<LessonTimelineResponse> lessonResponses) {
        ModuleTimelineResponse response = new ModuleTimelineResponse();

        response.setModuleId(module.getModuleId());
        response.setLessonDurationSeconds(module.getLessonDurationSeconds());
        response.setAssessmentDurationSeconds(module.getAssessmentDurationSeconds());
        response.setTotalDurationSeconds(module.getTotalDurationSeconds());

        response.setLessons(lessonResponses);

        return response;
    }

    private LessonTimelineResponse mapLesson(LessonKnowledgeEntity lesson) {
        LessonTimelineResponse response = new LessonTimelineResponse();

        response.setLessonId(lesson.getLessonId());
        response.setStreamDurationSeconds(lesson.getStreamDurationSeconds());
        response.setAssessmentDurationSeconds(lesson.getAssessmentDurationSeconds());
        response.setTotalDurationSeconds(lesson.getTotalDurationSeconds());
        response.setEstimatedReadTime(lesson.getEstimatedReadTime());

        return response;
    }
}
