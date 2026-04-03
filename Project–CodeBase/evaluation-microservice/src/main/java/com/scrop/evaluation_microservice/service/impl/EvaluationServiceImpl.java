package com.scrop.evaluation_microservice.service.impl;

import com.scrop.evaluation_microservice.client.CcmClient;
import com.scrop.evaluation_microservice.entitty.LearningTrendAggregate;
import com.scrop.evaluation_microservice.entitty.ModuleEvaluationSummary;
import com.scrop.evaluation_microservice.entitty.QuizAttempt;
import com.scrop.evaluation_microservice.entitty.QuizPerformanceEvent;
import com.scrop.evaluation_microservice.model.*;
import com.scrop.evaluation_microservice.repositories.LearningTrendAggregateRepository;
import com.scrop.evaluation_microservice.repositories.ModuleEvaluationSummaryRepository;
import com.scrop.evaluation_microservice.repositories.QuizAttemptRepository;
import com.scrop.evaluation_microservice.repositories.QuizPerformanceEventRepository;
import com.scrop.evaluation_microservice.service.EvaluationService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EvaluationServiceImpl implements EvaluationService {

    private final CcmClient ccmClient;
    private final QuizAttemptRepository attemptRepo;
    private final ModuleEvaluationSummaryRepository moduleRepo;
    private final LearningTrendAggregateRepository trendRepo;
    private final QuizPerformanceEventRepository eventRepo;


    @Override
    public QuizSubmissionResponse submitQuiz(QuizSubmissionRequest request) {

        QuizEntity quiz = ccmClient.getQuiz(request.getQuizId());

        // 2️⃣ Evaluate
        int obtained = 0;
        int total = 0;

        for (QuizQuestion question : quiz.getQuestions()) {

            total += question.getMarks();

            AnswerDto submitted =
                    request.getAnswers()
                            .stream()
                            .filter(a -> a.getQuestionId().equals(question.getId()))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("Missing answer"));

            if (submitted.getSelectedOptionIndex() ==
                    question.getCorrectOptionIndex()) {

                obtained += question.getMarks();
            }
        }

        double percentage = (obtained * 100.0) / total;
        boolean passed = percentage >= 70.0;

        // 3️⃣ Determine attempt number
        int attemptNumber =
                (int) attemptRepo.countByEnrollmentIdAndQuizId(
                        request.getEnrollmentId(),
                        request.getQuizId()
                ) + 1;

        // 4️⃣ Append QuizAttempt
        QuizAttempt attempt = new QuizAttempt();
        attempt.setEnrollmentId(request.getEnrollmentId());
        attempt.setQuizId(request.getQuizId());
        attempt.setModuleId(quiz.getModuleId());
        attempt.setAttemptNumber(attemptNumber);
        attempt.setObtainedMarks(obtained);
        attempt.setTotalMarks(total);
        attempt.setPercentage(percentage);
        attempt.setPassed(passed);
        attempt.setAttemptedAt(LocalDateTime.now());

        attemptRepo.save(attempt);

        // 5️⃣ Append Performance Event
        QuizPerformanceEvent event = new QuizPerformanceEvent();
        event.setEnrollmentId(request.getEnrollmentId());
        event.setModuleId(quiz.getModuleId());
        event.setQuizId(request.getQuizId());
        event.setPercentage(percentage);
        event.setAttemptNumber(attemptNumber);
        event.setAttemptedAt(LocalDateTime.now());

        eventRepo.save(event);

        // 6️⃣ Recalculate Module Aggregate (BEST ATTEMPT)
        recalculateModuleAggregate(request.getEnrollmentId(), quiz.getModuleId());

        // 7️⃣ Recalculate Learning Trend
        recalculateLearningTrend(request.getEnrollmentId());

        return QuizSubmissionResponse.builder()
                .obtainedMarks(obtained)
                .totalMarks(total)
                .percentage(percentage)
                .passed(passed)
                .build();
    }
    private void recalculateModuleAggregate(UUID enrollmentId, String moduleId) {

        List<QuizAttempt> attempts =
                attemptRepo.findByEnrollmentIdAndModuleId(enrollmentId, moduleId);

        Map<String, Double> bestPerQuiz = new HashMap<>();
        Map<String, Integer> maxMarksPerQuiz = new HashMap<>();

        for (QuizAttempt attempt : attempts) {

            bestPerQuiz.merge(
                    attempt.getQuizId(),
                    attempt.getPercentage(),
                    Math::max
            );

            maxMarksPerQuiz.put(
                    attempt.getQuizId(),
                    attempt.getTotalMarks()
            );
        }

        double totalPercentageSum = bestPerQuiz.values()
                .stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        int quizCount = bestPerQuiz.size();

        double aggregate = quizCount == 0 ? 0 : totalPercentageSum / quizCount;

        boolean passed = aggregate >= 70.0;

        ModuleEvaluationSummary summary =
                moduleRepo.findByEnrollmentIdAndModuleId(enrollmentId, moduleId)
                        .orElse(new ModuleEvaluationSummary());

        summary.setEnrollmentId(enrollmentId);
        summary.setModuleId(moduleId);
        summary.setAggregatePercentage(aggregate);
        summary.setPassed(passed);
        summary.setUpdatedAt(LocalDateTime.now());

        moduleRepo.save(summary);
    }
    private void recalculateLearningTrend(UUID enrollmentId) {

        List<QuizAttempt> attempts =
                attemptRepo.findByEnrollmentId(enrollmentId);

        if (attempts.isEmpty()) return;

        attempts.sort(Comparator.comparing(QuizAttempt::getAttemptedAt));

        double overallAvg = attempts.stream()
                .mapToDouble(QuizAttempt::getPercentage)
                .average()
                .orElse(0);

        double recentAvg = attempts.stream()
                .skip(Math.max(0, attempts.size() - 5))
                .mapToDouble(QuizAttempt::getPercentage)
                .average()
                .orElse(0);

        double improvement = recentAvg - overallAvg;

        LearningTrendAggregate trend =
                trendRepo.findByEnrollmentId(enrollmentId)
                        .orElse(new LearningTrendAggregate());

        trend.setEnrollmentId(enrollmentId);
        trend.setRecentAverage(recentAvg);
        trend.setImprovementRate(improvement);
        trend.setConsistencyScore(0.0); // later
        trend.setLastCalculatedAt(LocalDateTime.now());

        trendRepo.save(trend);
    }
    @Override
    public ModuleQuizResult getModuleQuizResult(UUID enrollmentId, String moduleId){
        List<QuizEntity> quizzes = ccmClient.getQuizzesByModule(moduleId);

        int totalQuizCount = quizzes.size();

        if (totalQuizCount == 0) {
            return new ModuleQuizResult(true, 100.0);
        }

        // 2️⃣ Fetch attempts
        List<QuizAttempt> attempts =
                attemptRepo.findByEnrollmentIdAndModuleId(enrollmentId, moduleId);

        Set<String> attemptedQuizIds =
                attempts.stream()
                        .map(QuizAttempt::getQuizId)
                        .collect(Collectors.toSet());

        boolean allCompleted =
                attemptedQuizIds.size() == totalQuizCount;

        // 3️⃣ Fetch aggregate
        double aggregate =
                moduleRepo.findByEnrollmentIdAndModuleId(enrollmentId, moduleId)
                        .map(ModuleEvaluationSummary::getAggregatePercentage)
                        .orElse(0.0);

        ModuleQuizResult result = new ModuleQuizResult();
        result.setAllQuizzesCompleted(allCompleted);
        result.setAggregatePercentage(aggregate);

        return result;
    }
}
