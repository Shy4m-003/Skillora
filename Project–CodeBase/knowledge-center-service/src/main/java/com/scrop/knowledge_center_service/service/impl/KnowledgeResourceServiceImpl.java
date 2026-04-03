package com.scrop.knowledge_center_service.service.impl;

import com.scrop.knowledge_center_service.converter.KnowledgeResourceConverter;
import com.scrop.knowledge_center_service.entity.resource.KnowledgeResourceEntity;
import com.scrop.knowledge_center_service.exceptions.ResourceNotFoundException;
import com.scrop.knowledge_center_service.exceptions.UnauthorizedActionException;
import com.scrop.knowledge_center_service.model.resource.ResourceUploadDto;
import com.scrop.knowledge_center_service.model.patch.ResourceUploadPatchDto;
import com.scrop.knowledge_center_service.repository.resource.KnowledgeResourceRepository;
import com.scrop.knowledge_center_service.service.KnowledgeResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class KnowledgeResourceServiceImpl implements KnowledgeResourceService {

    @Autowired
    private KnowledgeResourceRepository knowledgeResourceRepository;
    @Autowired
    private KnowledgeResourceConverter converter;

    @Override
    public UUID upload(ResourceUploadDto dto,String tutorId) {
        KnowledgeResourceEntity e;
        e = converter.toEntity(dto, tutorId);
        return knowledgeResourceRepository.save(e).getId();
    }

    @Override
    public void update(ResourceUploadPatchDto dto,String tutorId) {
        KnowledgeResourceEntity resource = knowledgeResourceRepository.findById(dto.getResourceId())
                .orElseThrow(() -> new ResourceNotFoundException("resource not found"));
        if(resource.getTutorId().equals(tutorId)){
            throw new UnauthorizedActionException("only owner can edit");
        }
        if(dto.getTitle() != null){
            resource.setTitle(dto.getTitle());
        }
        if(dto.getDescription() != null){
            resource.setDescription(dto.getDescription());
        }
        if(dto.getResourceType() != null){
            resource.setResourceType(dto.getResourceType());
        }
        if(dto.getUrl() != null){
            resource.setUrl(dto.getUrl());
        }
        if(dto.getDurationSeconds() != null){
            resource.setDurationSeconds(dto.getDurationSeconds());
        }
        resource.setUpdatedAt(Instant.now());
        knowledgeResourceRepository.save(resource);
    }

}
