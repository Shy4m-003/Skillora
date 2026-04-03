package com.scrop.evaluation_microservice.service;

import com.scrop.evaluation_microservice.model.ModuleQuizResult;
import com.scrop.evaluation_microservice.model.QuizSubmissionRequest;
import com.scrop.evaluation_microservice.model.QuizSubmissionResponse;

import java.util.UUID;

public interface EvaluationService {
    QuizSubmissionResponse submitQuiz(QuizSubmissionRequest request);
    ModuleQuizResult getModuleQuizResult(UUID enrollmentId, String moduleId);
}
