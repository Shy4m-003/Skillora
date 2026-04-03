package com.scrop.knowledge_center_service.event_manager;

import com.scrop.knowledge_center_service.service.impl.LessonKnowledgeServiceImpl;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// import java.util.UUID;

@Component
public class DeletionListener {


    @Autowired
    private LessonKnowledgeServiceImpl lessonKnowledgeService;

   // @KafkaListener(topics = "assessment.events")
    @Transactional
    public void handleAssessmentDeleted(String assessmentId) {
       // lessonKnowledgeService.cleanupAssessment(UUID.fromString(assessmentId));
    }

   // @KafkaListener(topics = "lesson.deleted")
    @Transactional
    public void handleLessonDeleted(String lessonId){
        lessonKnowledgeService.deleteLesson(lessonId);
    }

}
