package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.assessments.SkillQuizEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SkillQuizRepository extends MongoRepository<SkillQuizEntity, String> {

    Optional<SkillQuizEntity> findBySkillId(String skillId);
}
