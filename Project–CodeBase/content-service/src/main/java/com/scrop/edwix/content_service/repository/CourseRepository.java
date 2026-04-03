package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.enums.CourseLevel;
import com.scrop.edwix.content_service.enums.CourseStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CourseRepository extends MongoRepository<CourseEntity,String> {
    List<CourseEntity> findTop3ByStatusAndLevelOrderByRankingFinalRankDesc(
            CourseStatus status,
            CourseLevel level
    );
}
