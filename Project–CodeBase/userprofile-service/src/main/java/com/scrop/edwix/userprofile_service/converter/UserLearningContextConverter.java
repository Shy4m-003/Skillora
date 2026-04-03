package com.scrop.edwix.userprofile_service.converter;

import com.scrop.edwix.userprofile_service.entity.learningcontext.LearningContextDocument;
import com.scrop.edwix.userprofile_service.model.learning_context.LearningContextDto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserLearningContextConverter {

    public LearningContextDocument toEntity(LearningContextDto dto) {
        if (dto == null) return null;

        LearningContextDocument entity = new LearningContextDocument();
        entity.setUserCredentialId(dto.getUserCredentialId());
        entity.setLearningModePreference(dto.getLearningModePreference());
        entity.setTimeCommitment(dto.getTimeCommitment());
        entity.setLearningPace(dto.getLearningPace());
        entity.setPreferredDifficulty(dto.getPreferredDifficulty());
        entity.setOnboardingStep(dto.getOnboardingStep());
        entity.setCurrentSkillIds(dto.getCurrentSkillIds());
        entity.setSelectedDomainIds(dto.getSelectedDomainIds());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setLastActiveAt(LocalDateTime.now());
        // Convert current skills

        return entity;
    }

    // Entity → DTO
    public LearningContextDto toDto(LearningContextDocument entity) {
        if (entity == null) return null;

        LearningContextDto dto = new LearningContextDto();
        dto.setUserCredentialId(entity.getUserCredentialId());
        dto.setLearningModePreference(entity.getLearningModePreference());
        dto.setTimeCommitment(entity.getTimeCommitment());
        dto.setLearningPace(entity.getLearningPace());
        dto.setPreferredDifficulty(entity.getPreferredDifficulty());


        return dto;
    }
}
