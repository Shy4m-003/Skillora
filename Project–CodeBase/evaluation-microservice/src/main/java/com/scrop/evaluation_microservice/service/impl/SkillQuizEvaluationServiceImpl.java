package com.scrop.evaluation_microservice.service.impl;

import com.scrop.evaluation_microservice.client.CcmClient;
import com.scrop.evaluation_microservice.entitty.CurrentLevel;
import com.scrop.evaluation_microservice.entitty.SkillQuizMarks;
import com.scrop.evaluation_microservice.model.*;
import com.scrop.evaluation_microservice.repositories.SkillQuizMarksRepository;
import com.scrop.evaluation_microservice.service.SkillQuizEvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillQuizEvaluationServiceImpl implements SkillQuizEvaluationService {
    private final CcmClient ccmClient;
    private final SkillQuizMarksRepository skillQuizMarksRepo;
    @Override
    public SkillQuizResponseDto submitQuiz(SkillQuizSubmissionRequest request) {
        SkillQuizEntity quiz = ccmClient.getSkillQuiz(request.getQuizId());

        int totalMarks = 0;
        int obtainedMarks = 0;

        Map<String, Integer> answerMap = request.getAnswers().stream()
                .collect(Collectors.toMap(AnswerDto::getQuestionId, AnswerDto::getSelectedOptionIndex));

        // 2️⃣ Evaluate answers
        for (QuizQuestion q : quiz.getQuestions()) {
            totalMarks += q.getMarks();
            Integer selectedOption = answerMap.get(q.getId());
            if (selectedOption != null && selectedOption == q.getCorrectOptionIndex()) {
                obtainedMarks += q.getMarks();
            }
        }

        // 3️⃣ Determine skill level
        CurrentLevel level = determineLevel(obtainedMarks, totalMarks);

        // 4️⃣ Save result
        SkillQuizMarks marks = skillQuizMarksRepo.findByUserIdAndSkillId(request.getUserId(), request.getSkillId())
                .orElse(new SkillQuizMarks());

        marks.setUserId(request.getUserId());
        marks.setSkillId(request.getSkillId());
        marks.setMarks(obtainedMarks);
        marks.setLevel(level);
        marks.setEvaluatedAt(LocalDateTime.now());

        skillQuizMarksRepo.save(marks);

        // 5️⃣ Return DTO
        return new SkillQuizResponseDto(obtainedMarks, level);
    }

    @Override
    public SkillQuizMarks fetchQuizById(Long userId) {
        return skillQuizMarksRepo.findByUserId(userId).orElseThrow(() -> new RuntimeException("Quiz not Found"));
    }

    private CurrentLevel determineLevel(int obtained, int total) {
        double pct = ((double) obtained / total) * 100;
        if (pct < 50) return CurrentLevel.BEGINNER;
        else if (pct < 80) return CurrentLevel.INTERMEDIATE;
        else return CurrentLevel.ADVANCED;
    }

}
