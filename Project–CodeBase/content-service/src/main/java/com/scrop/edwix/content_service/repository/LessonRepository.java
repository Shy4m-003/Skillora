package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.content.LessonEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LessonRepository extends MongoRepository<LessonEntity, String> {

}
