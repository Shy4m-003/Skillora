package com.scrop.evaluation_microservice.repositories;

import com.scrop.evaluation_microservice.entitty.SkillQuizMarks;
import org.springframework.data.jpa.repository.JpaRepository;



import java.util.Optional;

public interface SkillQuizMarksRepository extends JpaRepository<SkillQuizMarks, Long> {
    Optional<SkillQuizMarks> findByUserId(Long userId);
    Optional<SkillQuizMarks> findByUserIdAndSkillId(Long userId, String skillId);
}
