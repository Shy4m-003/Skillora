package com.scrop.edwix.userprofile_service.repository.mongo;

import com.scrop.edwix.userprofile_service.entity.learningcontext.DomainSkill;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DomainSkillRepository extends MongoRepository<DomainSkill,String> {
}
