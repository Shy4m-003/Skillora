package com.scrop.enrollment_microservice.service.impl;

import com.scrop.enrollment_microservice.client.CcmClient;
import com.scrop.enrollment_microservice.client.EvaluationClient;
import com.scrop.enrollment_microservice.client.KcClient;
import com.scrop.enrollment_microservice.entity.*;
import com.scrop.enrollment_microservice.enums.EnrollmentStatus;
import com.scrop.enrollment_microservice.model.*;
import com.scrop.enrollment_microservice.repository.*;
import com.scrop.enrollment_microservice.service.EnrollmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final KcClient kcClient;
    private final EnrollmentRepository enrollmentRepository;
    private final ModuleTimelineSnapshotRepository moduleTimeLineRepository;
    private final LessonTimelineSnapshotRepository lessonTimelineRepository;
    private final ModuleProgressRepository moduleProgressRepository;
    private final CcmClient client;
    private final ModuleStructureRepository moduleStructureRepository;
    private final EvaluationClient evaluationClient;

    @Transactional
    @Override
    public UUID enroll(Long studentId, String courseId) {

        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new IllegalStateException("Already enrolled");
        }

        CourseStructureDto structureDto = null;
        CourseTimelineDto timelineDto = null;

        try {
            structureDto = client.getModuleOrder(courseId);
        } catch (Exception e) {
            // log error but continue
        }

        try {
            timelineDto = kcClient.getCourseTimeline(courseId);
        } catch (Exception e) {
            // log error but continue
        }

        EnrollmentEntity enrollment = new EnrollmentEntity();
        enrollment.setStudentId(studentId);
        enrollment.setCourseId(courseId);
        enrollment.setStatus(EnrollmentStatus.ACTIVE);

        LocalDateTime start = LocalDateTime.now();

        Long totalSeconds = 0L;

        if (timelineDto != null && timelineDto.getCourseTotalTimelineSeconds() != null) {
            totalSeconds = timelineDto.getCourseTotalTimelineSeconds();
        }

        enrollment.setCourseTotalTimelineSeconds(totalSeconds.intValue());

        int calculatedDays = (int) Math.ceil(totalSeconds / 3600.0);
        int durationDays = Math.max(7, Math.min(calculatedDays, 60));

        LocalDateTime deadline = start.plusDays(durationDays);

        double expectedDailySeconds = durationDays == 0 ? 0 : (double) totalSeconds / durationDays;

        enrollment.setCourseStartDate(start);
        enrollment.setCourseDeadline(deadline);
        enrollment.setAdaptiveTimeLine(deadline);
        enrollment.setExpectedDailySeconds(expectedDailySeconds);
        enrollment.setCreatedAt(start);
        enrollment.setUpdatedAt(start);

        enrollmentRepository.save(enrollment);

        UUID enrollmentId = enrollment.getId();

        if (structureDto != null) {
            saveModuleStructure(enrollmentId, structureDto);
            createModuleProgress(enrollmentId, structureDto);
            unlockFirstModule(enrollmentId);
        }

        if (timelineDto != null) {
            saveTimelineSnapshots(enrollmentId, timelineDto);
        }

        return enrollmentId;
    }
    @Override
    @Transactional
    public UnlockNextModuleResponse unlockNextModule(UnlockNextModuleRequest request) {
        UUID enrollmentId = request.getEnrollmentId();
        String moduleId = request.getModuleId();
        ModuleQuizResult result =
                evaluationClient.getModuleQuizResult(enrollmentId, moduleId);
        if (!result.isAllQuizzesCompleted()) {
            return new UnlockNextModuleResponse(
                    false,
                    "Complete all quizzes before unlocking next module."
            );
        }

        if (result.getAggregatePercentage() < 70.0) {
            return new UnlockNextModuleResponse(
                    false,
                    "Minimum 70% aggregate required to unlock next module."
            );
        }
        ModuleProgress current =
                moduleProgressRepository
                        .findByEnrollmentIdAndModuleId(enrollmentId, moduleId)
                        .orElseThrow(() ->
                                new RuntimeException("Module progress not found"));

        if (Boolean.TRUE.equals(current.getIsCompleted())) {
            return new UnlockNextModuleResponse(
                    false,
                    "Module already completed."
            );
        }
        current.setIsCompleted(true);
        current.setCompletedAt(LocalDateTime.now());
        moduleProgressRepository.save(current);

        // 3️⃣ Find Next Module in Sequence
        EnrollmentModuleStructure currentStructure =
                moduleStructureRepository
                        .findByEnrollmentIdAndModuleId(enrollmentId, moduleId)
                        .orElseThrow();

        Integer currentOrder = currentStructure.getSequenceOrder();

        Optional<EnrollmentModuleStructure> nextModuleOpt =
                moduleStructureRepository
                        .findFirstByEnrollmentIdAndSequenceOrderGreaterThanOrderBySequenceOrderAsc(
                                enrollmentId,
                                currentOrder
                        );

        if (nextModuleOpt.isEmpty()) {
            // Last module → course completed
            return new UnlockNextModuleResponse(
                    true,
                    "Course completed successfully."
            );
        }

        // 4️⃣ Unlock Next Module
        EnrollmentModuleStructure nextModule = nextModuleOpt.get();

        ModuleProgress nextProgress =
                moduleProgressRepository
                        .findByEnrollmentIdAndModuleId(
                                enrollmentId,
                                nextModule.getModuleId()
                        )
                        .orElseThrow();

        nextProgress.setIsUnlocked(true);
        nextProgress.setUnlockedAt(LocalDateTime.now());
        moduleProgressRepository.save(nextProgress);

        return new UnlockNextModuleResponse(
                true,
                "Next module unlocked successfully."
        );
    }

    @Override
    public String getCourseId(Long userId) {
        EnrollmentEntity entity = enrollmentRepository.findByStudentId(userId);
        return entity.getCourseId();
    }

    private void saveModuleStructure(UUID enrollmentId,
                                     CourseStructureDto structureDto) {

        for (ModuleOrderDto moduleDto : structureDto.getModules()) {

            EnrollmentModuleStructure row =
                    new EnrollmentModuleStructure();

            row.setEnrollmentId(enrollmentId);
            row.setCourseId(structureDto.getCourseId());
            row.setModuleId(moduleDto.getModuleId());
            row.setSequenceOrder(moduleDto.getSequenceOrder());
            row.setCreatedAt(LocalDateTime.now());

            moduleStructureRepository.save(row);
        }
    }
    private void saveTimelineSnapshots(UUID enrollmentId,
                                       CourseTimelineDto timelineDto) {

        for (ModuleTimelineDto moduleDto : timelineDto.getModules()) {

            ModuleTimelineSnapshot moduleSnapshot =
                    new ModuleTimelineSnapshot();

            moduleSnapshot.setEnrollmentId(enrollmentId);
            moduleSnapshot.setModuleId(moduleDto.getModuleId());
            moduleSnapshot.setModuleTotalTimelineSeconds(moduleDto.getTotalDurationSeconds());
            moduleSnapshot.setAssessmentTimelineSeconds(moduleDto.getAssessmentDurationSeconds());
            moduleSnapshot.setCreatedAt(LocalDateTime.now());
            moduleTimeLineRepository.save(moduleSnapshot);

            for (LessonTimelineDto lessonDto : moduleDto.getLessons()) {

                LessonTimelineSnapshot lessonSnapshot = new LessonTimelineSnapshot();
                lessonSnapshot.setEnrollmentId(enrollmentId);
                lessonSnapshot.setModuleId(moduleDto.getModuleId());
                lessonSnapshot.setLessonId(lessonDto.getLessonId());
                lessonSnapshot.setStreamTimelineSeconds(lessonDto.getStreamDurationSeconds());
                lessonSnapshot.setAssessmentTimelineSeconds(lessonDto.getAssessmentDurationSeconds());
                lessonSnapshot.setTotalDurationSeconds(lessonDto.getTotalDurationSeconds());
                lessonSnapshot.setCreatedAt(LocalDateTime.now());
                lessonTimelineRepository.save(lessonSnapshot);
            }
        }
    }
    private void createModuleProgress(UUID enrollmentId,
                                      CourseStructureDto structureDto) {

        for (ModuleOrderDto moduleDto : structureDto.getModules()) {

            ModuleProgress progress = new ModuleProgress();
            progress.setEnrollmentId(enrollmentId);
            progress.setModuleId(moduleDto.getModuleId());
            progress.setIsUnlocked(false);
            progress.setIsCompleted(false);

            moduleProgressRepository.save(progress);
        }
    }
    private void unlockFirstModule(UUID enrollmentId) {

        EnrollmentModuleStructure first =
                moduleStructureRepository
                        .findFirstByEnrollmentIdOrderBySequenceOrderAsc(enrollmentId)
                        .orElseThrow();

        ModuleProgress progress =
                moduleProgressRepository
                        .findByEnrollmentIdAndModuleId(
                                enrollmentId,
                                first.getModuleId())
                        .orElseThrow();

        progress.setIsUnlocked(true);
        progress.setUnlockedAt(LocalDateTime.now());

        moduleProgressRepository.save(progress);
    }

}
