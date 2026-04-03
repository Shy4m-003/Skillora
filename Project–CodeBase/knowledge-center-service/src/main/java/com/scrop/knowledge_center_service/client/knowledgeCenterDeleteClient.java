package com.scrop.knowledge_center_service.client;

import com.scrop.knowledge_center_service.service.impl.CourseKnowledgeServiceImpl;
import com.scrop.knowledge_center_service.service.impl.LessonKnowledgeServiceImpl;
import com.scrop.knowledge_center_service.service.impl.ModuleKnowledgeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "knowledge-center", url = "${kc.service.url}")

public class knowledgeCenterDeleteClient {

    @Autowired
    private LessonKnowledgeServiceImpl lessonKnowledgeService;
    @Autowired
    private ModuleKnowledgeServiceImpl moduleKnowledgeService;
    @Autowired
    private CourseKnowledgeServiceImpl courseKnowledgeService;

    @PostMapping("/lessons/{lessonId}/decrement")
    public void decrementLessonDuration(@PathVariable String lessonId){
        lessonKnowledgeService.deleteLesson(lessonId);
    }

    @PostMapping("/assessments/{assessmentId}/decrement")
    public void cleanUpAssessment(@PathVariable String assessmentId){
        lessonKnowledgeService.cleanupAssessment(assessmentId);
    }

    @PostMapping("/module/assessments-delete/{assessmentId}")
    public void cleanUpModuleAssessment(@PathVariable String assessmentId){
        moduleKnowledgeService.cleanupAssessment(assessmentId);
    }
    @PostMapping("/modules/module-delete/{moduleId}")
    public void deleteModule(@PathVariable String moduleId){
        moduleKnowledgeService.deleteModule(moduleId);
    }
    @PostMapping("/courses/course-delete/{courseId}")
    public void deleteCourse(@PathVariable String courseId){
        courseKnowledgeService.deleteCourse(courseId);
    }
}
