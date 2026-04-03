package com.scrop.enrollment_microservice.service;

import com.scrop.enrollment_microservice.entity.SkillProgress;

public interface SkillProgressService {
    SkillProgress getProgress(Long userId, String skillId);
    public SkillProgress updateProgress(Long userId, String skillId, SkillProgress.ProgressStatus status);
}
