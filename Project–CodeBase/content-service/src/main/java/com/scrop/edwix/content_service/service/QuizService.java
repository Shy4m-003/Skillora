package com.scrop.edwix.content_service.service;

import com.scrop.edwix.content_service.entity.assessments.QuizEntity;
import com.scrop.edwix.content_service.model.assessment.QuizDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.QuizPatchDto;

import java.util.List;

public interface QuizService {
    QuizEntity addQuiz(String courseId,QuizDto dto);
    QuizEntity patchQuiz(String courseId, QuizPatchDto patch);
    QuizEntity fetchQuiz(String quizId);
    List<QuizEntity> getQuizzesByModule(String moduleId);

}
