package com.scrop.enrollment_microservice.repository;

import com.scrop.enrollment_microservice.entity.SkillProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SkillProgressRepository extends JpaRepository<SkillProgress, Long> {
    Optional<SkillProgress> findByUserIdAndSkillId(Long userId, String skillId);
}
