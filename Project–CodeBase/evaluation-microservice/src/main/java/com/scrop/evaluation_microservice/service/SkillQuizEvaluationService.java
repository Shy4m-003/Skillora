package com.scrop.evaluation_microservice.service;

import com.scrop.evaluation_microservice.entitty.SkillQuizMarks;
import com.scrop.evaluation_microservice.model.SkillQuizResponseDto;
import com.scrop.evaluation_microservice.model.SkillQuizSubmissionRequest;

public interface SkillQuizEvaluationService {
    SkillQuizResponseDto submitQuiz(SkillQuizSubmissionRequest request);
    SkillQuizMarks fetchQuizById(Long userId);
}
