package com.scrop.edwix.userprofile_service.repository.mongo;

import com.scrop.edwix.userprofile_service.entity.learningcontext.LearningContextDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserLearningContextRepository extends MongoRepository<LearningContextDocument, String> {
    Optional<LearningContextDocument> findByUserCredentialId(Long id);
}
