package com.scrop.edwix.content_service.repository;

import com.scrop.edwix.content_service.entity.analytics.RankingSnapshot;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RankingSnapshotRepository extends MongoRepository<RankingSnapshot, String> {
}
