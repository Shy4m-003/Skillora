package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.assessments.QuizEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface QuizRepository extends MongoRepository<QuizEntity, String> {
    List<QuizEntity> findByModuleId(String moduleId);
}
