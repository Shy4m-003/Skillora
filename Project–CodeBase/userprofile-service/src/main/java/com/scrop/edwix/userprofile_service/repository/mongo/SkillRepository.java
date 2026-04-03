package com.scrop.edwix.userprofile_service.repository.mongo;

import com.scrop.edwix.userprofile_service.entity.analytics.SkillDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SkillRepository extends MongoRepository<SkillDocument, String> {
}
