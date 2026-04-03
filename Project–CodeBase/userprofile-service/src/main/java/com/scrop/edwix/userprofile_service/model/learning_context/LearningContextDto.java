package com.scrop.edwix.userprofile_service.model.learning_context;

import com.scrop.edwix.userprofile_service.entity.learningcontext.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter

public class LearningContextDto {

    private Long userCredentialId;
    private LearningMode learningModePreference;
    private Integer timeCommitment;
    private LearningPace learningPace;
    private DifficultyPreference preferredDifficulty;
    private OnboardingStep onboardingStep;
    private List<String> currentSkillIds;
    private List<String> selectedDomainIds;

}
