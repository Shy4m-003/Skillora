package com.scrop.enrollment_microservice.service.impl;

import com.scrop.enrollment_microservice.entity.DailyLearningActivity;
import com.scrop.enrollment_microservice.entity.EnrollmentEntity;
import com.scrop.enrollment_microservice.model.DailyLearningActivityRequest;
import com.scrop.enrollment_microservice.repository.DailyLearningActivityRepository;
import com.scrop.enrollment_microservice.repository.EnrollmentRepository;
import com.scrop.enrollment_microservice.service.DailyLearningService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;


@Service
@Transactional
@AllArgsConstructor
public class DailyLearningServiceImpl implements DailyLearningService {

    private final DailyLearningActivityRepository activityRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Transactional
    @Override
    public void recordLearning(DailyLearningActivityRequest request) {
        LocalDate today = LocalDate.now();
        DailyLearningActivity activity =
                activityRepository
                        .findByEnrollmentIdAndActivityDate(
                                request.getEnrollmentId(),
                                today
                        )
                        .orElseGet(() -> {
                            DailyLearningActivity newActivity =
                                    new DailyLearningActivity();
                            newActivity.setEnrollmentId(
                                    request.getEnrollmentId());
                            newActivity.setActivityDate(today);
                            newActivity.setTotalStreamSeconds(0L);
                            newActivity.setTotalSessions(0);
                            return newActivity;
                        });
        activity.setTotalStreamSeconds(
                activity.getTotalStreamSeconds()
                        + request.getSessionDurationSeconds()
        );

        activity.setTotalSessions(
                activity.getTotalSessions() + 1
        );

        activity.setUpdatedAt(LocalDateTime.now());

        activityRepository.save(activity);
        adjustAdaptedTimeline(request.getEnrollmentId());
    }

    @Transactional
    public void adjustAdaptedTimeline(UUID enrollmentId){
        EnrollmentEntity enrollment =
                enrollmentRepository.findById(enrollmentId)
                        .orElseThrow();

        long totalCourseSeconds =
                enrollment.getCourseTotalTimelineSeconds();

        long totalLearned =
                activityRepository.sumTotalStream(enrollmentId);

        long activeDays =
                activityRepository.countActiveDays(enrollmentId);

        if (activeDays < 1) return;

        double learningPace =
                (double) totalLearned / activeDays;

        long remaining =
                totalCourseSeconds - totalLearned;

        if (remaining <= 0) return;

        long estimatedActiveDays =
                (long) Math.ceil(remaining / learningPace);

        LocalDateTime newAdaptedDeadline =
                LocalDateTime.now().plusDays(estimatedActiveDays);

        enrollment.setAdaptiveTimeLine(newAdaptedDeadline);
        enrollment.setUpdatedAt(LocalDateTime.now());

        enrollmentRepository.save(enrollment);
    }
}
