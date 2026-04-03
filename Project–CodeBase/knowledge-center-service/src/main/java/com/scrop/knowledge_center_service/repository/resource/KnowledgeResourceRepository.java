package com.scrop.knowledge_center_service.repository.resource;

import com.scrop.knowledge_center_service.entity.resource.KnowledgeResourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface KnowledgeResourceRepository extends JpaRepository<KnowledgeResourceEntity, UUID> {
}
