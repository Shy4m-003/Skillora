package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.content.Domain;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DomainRepository extends MongoRepository<Domain, String> {
    List<Domain> findBySkillsSkillIdIn(List<String> skillIds);
}
