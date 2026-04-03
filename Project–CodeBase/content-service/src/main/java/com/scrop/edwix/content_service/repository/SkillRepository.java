package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.content.Skills;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SkillRepository extends MongoRepository<Skills, String> {
}
