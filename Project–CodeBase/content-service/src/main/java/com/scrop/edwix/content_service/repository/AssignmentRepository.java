package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.assessments.AssignmentEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AssignmentRepository extends MongoRepository<AssignmentEntity,String> {
}
