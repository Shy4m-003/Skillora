package com.scrop.knowledge_center_service.converter;

import com.scrop.knowledge_center_service.entity.resource.KnowledgeResourceEntity;
import com.scrop.knowledge_center_service.model.resource.ResourceUploadDto;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class KnowledgeResourceConverter {

    public KnowledgeResourceEntity toEntity(ResourceUploadDto dto,String tutorId){
        KnowledgeResourceEntity e = new KnowledgeResourceEntity();
        e.setId(UUID.randomUUID());
        e.setTutorId(tutorId);
        e.setTitle(dto.getTitle());
        e.setDescription(dto.getDescription());
        e.setResourceType(dto.getResourceType());
        e.setUrl(dto.getUrl());
        e.setDurationSeconds(dto.getDurationSeconds());
        e.setCreatedAt(Instant.now());
        e.setUpdatedAt(Instant.now());
        return e;
    }


}
