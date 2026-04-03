package com.scrop.edwix.userprofile_service.entity.learningcontext;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter

@Document(collection = "learning_context")

public class LearningContextDocument {
    @Id
    private String id;
    private Long userCredentialId;
    private LearningMode learningModePreference;
    private Integer timeCommitment;
    private LearningPace learningPace;
    private DifficultyPreference preferredDifficulty;
    private OnboardingStep onboardingStep;
    private List<String> currentSkillIds;
    private List<String> selectedDomainIds;
    private LocalDateTime createdAt;
    private LocalDateTime lastActiveAt;
}
