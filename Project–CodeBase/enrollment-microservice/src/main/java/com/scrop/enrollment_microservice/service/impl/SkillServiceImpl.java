package com.scrop.enrollment_microservice.service.impl;

import com.scrop.enrollment_microservice.entity.SkillProgress;
import com.scrop.enrollment_microservice.repository.SkillProgressRepository;
import com.scrop.enrollment_microservice.service.SkillProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SkillServiceImpl implements SkillProgressService {

    @Autowired
    private SkillProgressRepository repository;

    @Override
    public SkillProgress getProgress(Long userId, String skillId) {
        return repository.findByUserIdAndSkillId(userId, skillId)
                .orElseGet(() -> {
                    SkillProgress sp = new SkillProgress();
                    sp.setUserId(userId);
                    sp.setSkillId(skillId);
                    sp.setStatus(SkillProgress.ProgressStatus.QUIZ_PENDING);
                    return repository.save(sp);
                });
    }

    @Override
    public SkillProgress updateProgress(Long userId, String skillId, SkillProgress.ProgressStatus status) {
        SkillProgress sp = getProgress(userId, skillId);
        sp.setStatus(status);
        return repository.save(sp);
    }
}
