package com.scrop.edwix.content_service.converter;

import com.scrop.edwix.content_service.entity.assessments.QuizEntity;
import com.scrop.edwix.content_service.entity.assessments.QuizQuestion;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.model.assessment.QuizDto;
import com.scrop.edwix.content_service.model.assessment.QuizQuestionDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.QuizPatchDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.QuizQuestionPatchDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class QuizConverter {
    public QuizEntity toEntity(QuizDto dto) {
        QuizEntity entity = new QuizEntity();
        entity.setCourseId(dto.getCourseId());
        entity.setModuleId(dto.getModuleId());
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());

        if (dto.getQuestions() != null) {
            entity.setQuestions(dto.getQuestions().stream()
                    .map(this::toQuestionEntity)
                    .toList());
        }

        return entity;
    }
    private QuizQuestion toQuestionEntity(QuizQuestionDto dto) {
        QuizQuestion q = new QuizQuestion();

        q.setQuestion(dto.getQuestion());
        q.setOptions(dto.getOptions());
        q.setCorrectOptionIndex(dto.getCorrectOptionIndex());
        q.setMarks(dto.getMarks());
        return q;
    }
    public void applyPatch(QuizEntity entity, QuizPatchDto patch) {
        if (patch.getTitle() != null)
            entity.setTitle(patch.getTitle());

        if (patch.getDescription() != null)
            entity.setDescription(patch.getDescription());

        if (patch.getQuestions() != null) {
            patchQuestions(entity, patch.getQuestions());
        }
    }
    private void patchQuestions(QuizEntity entity, List<QuizQuestionPatchDto> patches) {
        if (entity.getQuestions() == null) {
            entity.setQuestions(new ArrayList<>());
        }

        for (QuizQuestionPatchDto patch : patches) {
            switch (patch.getAction()) {
                case ADD -> entity.getQuestions().add(buildQuestion(patch));
                case UPDATE -> updateQuestion(entity, patch);
                case REMOVE -> removeQuestion(entity, patch.getQuestionId());
            }
        }
    }
    private QuizQuestion buildQuestion(QuizQuestionPatchDto patch) {
        QuizQuestion q = new QuizQuestion();
        q.setId(UUID.randomUUID().toString());
        q.setQuestion(patch.getQuestion());
        q.setOptions(patch.getOptions());
        q.setCorrectOptionIndex(patch.getCorrectOptionIndex());
        q.setMarks(patch.getMarks());
        return q;
    }

    private void updateQuestion(QuizEntity entity, QuizQuestionPatchDto patch) {
        QuizQuestion q = entity.getQuestions().stream()
                .filter(x -> x.getId().equals(patch.getQuestionId()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        if (patch.getQuestion() != null) q.setQuestion(patch.getQuestion());
        if (patch.getOptions() != null) q.setOptions(patch.getOptions());
        if (patch.getCorrectOptionIndex() != null) q.setCorrectOptionIndex(patch.getCorrectOptionIndex());
        if (patch.getMarks() != null) q.setMarks(patch.getMarks());
    }

    private void removeQuestion(QuizEntity entity, String questionId) {
        boolean removed = entity.getQuestions()
                .removeIf(q -> q.getId().equals(questionId));

        if (!removed) {
            throw new ResourceNotFoundException("Question not found");
        }
    }
}
