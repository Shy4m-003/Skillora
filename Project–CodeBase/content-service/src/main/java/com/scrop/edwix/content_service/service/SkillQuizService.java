package com.scrop.edwix.content_service.service;

import com.scrop.edwix.content_service.entity.assessments.SkillQuizEntity;
import com.scrop.edwix.content_service.model.assessment.SkillQuizDto;

public interface SkillQuizService {
    void addSkillQuiz(SkillQuizDto dto);
    SkillQuizEntity getQuizBySkillId(String skillId);
    SkillQuizEntity getQuiz(String quizId);
}
