package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.content.ModuleEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ModuleRepository extends MongoRepository<ModuleEntity, String> {

}
