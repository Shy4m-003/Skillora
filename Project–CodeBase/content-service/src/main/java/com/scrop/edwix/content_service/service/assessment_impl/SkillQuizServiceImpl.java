package com.scrop.edwix.content_service.service.assessment_impl;


import com.scrop.edwix.content_service.entity.assessments.QuizQuestion;
import com.scrop.edwix.content_service.entity.assessments.SkillQuizEntity;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.model.assessment.QuizQuestionDto;
import com.scrop.edwix.content_service.model.assessment.SkillQuizDto;
import com.scrop.edwix.content_service.repository.SkillQuizRepository;
import com.scrop.edwix.content_service.service.SkillQuizService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class SkillQuizServiceImpl implements SkillQuizService {

    @Autowired
    private SkillQuizRepository skillQuizRepository;
    @Override
    public void addSkillQuiz(SkillQuizDto dto) {
        SkillQuizEntity e = new SkillQuizEntity();
        e.setSkillId(dto.getSkillId());
        e.setTitle(dto.getTitle());
        e.setDescription(dto.getDescription());

        if (dto.getQuestions() != null) {
            e.setQuestions(
                    dto.getQuestions()
                            .stream()
                            .map(this::toQuestionEntity)
                            .toList()
            );
        }

        skillQuizRepository.save(e);
    }

    @Override
    public SkillQuizEntity getQuizBySkillId(String skillId) {
        return skillQuizRepository.findBySkillId(skillId)
                .orElseThrow(() -> new RuntimeException("Quiz not found for skillId: " + skillId));
    }

    @Override
    public SkillQuizEntity getQuiz(String quizId) {
        return skillQuizRepository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
    }

    private QuizQuestion toQuestionEntity(QuizQuestionDto dto) {
        QuizQuestion q = new QuizQuestion();
        q.setId(UUID.randomUUID().toString());
        q.setQuestion(dto.getQuestion());
        q.setOptions(dto.getOptions());
        q.setCorrectOptionIndex(dto.getCorrectOptionIndex());
        q.setMarks(dto.getMarks());
        return q;
    }

}
