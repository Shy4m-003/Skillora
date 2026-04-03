package com.scrop.enrollment_microservice.service.impl;

import com.scrop.enrollment_microservice.entity.LessonStreamLog;
import com.scrop.enrollment_microservice.entity.LessonTimeAggregate;
import com.scrop.enrollment_microservice.model.LessonStreamEventRequest;
import com.scrop.enrollment_microservice.repository.LessonStreamEventRepository;
import com.scrop.enrollment_microservice.repository.LessonTimeAggregateRepository;
import com.scrop.enrollment_microservice.service.LessonStreamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LessonStreamServiceImpl implements LessonStreamService {

    private final LessonStreamEventRepository eventRepository;
    private final LessonTimeAggregateRepository aggregateRepository;

    @Transactional
    @Override
    public void recordLessonStream(LessonStreamEventRequest request) {
        LessonStreamLog event = new LessonStreamLog();
        event.setEnrollmentId(request.getEnrollmentId());
        event.setModuleId(request.getModuleId());
        event.setLessonId(request.getLessonId());
        event.setSessionDurationSeconds(request.getSessionDurationSeconds());
        event.setStartedAt(request.getStartedAt());
        event.setEndedAt(request.getEndedAt());
        event.setCreatedAt(LocalDateTime.now());

        eventRepository.save(event);

        LessonTimeAggregate aggregate =
                aggregateRepository
                        .findByEnrollmentIdAndLessonId(
                                request.getEnrollmentId(),
                                request.getLessonId()
                        )
                        .orElseGet(() -> {
                            LessonTimeAggregate newAgg = new LessonTimeAggregate();
                            newAgg.setEnrollmentId(request.getEnrollmentId());
                            newAgg.setLessonId(request.getLessonId());
                            newAgg.setTotalStreamSeconds(0L);
                            newAgg.setTotalSessions(0);
                            return newAgg;
                        });

        aggregate.setTotalStreamSeconds(
                aggregate.getTotalStreamSeconds()
                        + request.getSessionDurationSeconds()
        );

        aggregate.setTotalSessions(
                aggregate.getTotalSessions() + 1
        );

        aggregate.setUpdatedAt(LocalDateTime.now());

        aggregateRepository.save(aggregate);
    }
}
