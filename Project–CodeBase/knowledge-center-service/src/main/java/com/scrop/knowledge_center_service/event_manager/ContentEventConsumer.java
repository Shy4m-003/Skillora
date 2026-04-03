package com.scrop.knowledge_center_service.event_manager;


import com.scrop.knowledge_center_service.entity.analytics.LessonKnowledgeEntity;
import com.scrop.knowledge_center_service.model.CourseCreatedEvent;
import com.scrop.knowledge_center_service.model.LessonCreatedEvent;
import com.scrop.knowledge_center_service.model.ModuleCreatedEvent;
import com.scrop.knowledge_center_service.repository.analytics.CourseKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.LessonKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.ModuleKnowledgeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
// import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class ContentEventConsumer {
    private final LessonKnowledgeRepository lessonRepo;
    private final ModuleKnowledgeRepository moduleRepo;
    private final CourseKnowledgeRepository courseRepo;

    //@KafkaListener(topics = "lesson-created")
    @Transactional
    public void onLessonCreated(LessonCreatedEvent e) {

        LessonKnowledgeEntity l = new LessonKnowledgeEntity();
        l.setLessonId(e.getLessonId());
        l.setModuleId(e.getModuleId());
        l.setCourseId(e.getCourseId());
        l.setLastUpdated(Instant.now());
        lessonRepo.save(l);

        moduleRepo.saveIfAbsent(
                e.getModuleId(), e.getCourseId(), Instant.now()
        );
        courseRepo.saveIfAbsent(
                e.getCourseId(), 0, Instant.now()
        );
    }
    //@KafkaListener(topics = "module-created")
    @Transactional
    public void onModuleCreated(ModuleCreatedEvent e) {

        moduleRepo.saveIfAbsent(
                e.getModuleId(), e.getCourseId(), Instant.now()
        );

        courseRepo.saveIfAbsent(
                e.getCourseId(), 0, Instant.now()
        );
    }
    //@KafkaListener(topics = "course-created")
    @Transactional
    public void onCourseCreated(CourseCreatedEvent e) {

        courseRepo.saveIfAbsent(
                e.getCourseId(), 0, Instant.now()
        );
    }


}
