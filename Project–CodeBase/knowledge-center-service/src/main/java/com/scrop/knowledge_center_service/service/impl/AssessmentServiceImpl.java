package com.scrop.knowledge_center_service.service.impl;

import com.scrop.knowledge_center_service.converter.AssessmentConverter;
import com.scrop.knowledge_center_service.entity.assessment.AssessmentMetadataEntity;
import com.scrop.knowledge_center_service.model.resource.AssessmentMetadataDTO;
import com.scrop.knowledge_center_service.repository.assessment.AssessmentResourceRepository;
import com.scrop.knowledge_center_service.service.AssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
public class AssessmentServiceImpl implements AssessmentService {

    @Autowired
    private AssessmentResourceRepository assessmentResourceRepository;
    @Autowired
    private AssessmentConverter converter;

    @Override
    public UUID upload(AssessmentMetadataDTO dto) {
        AssessmentMetadataEntity e;
        e = converter.toEntity(dto);
        return assessmentResourceRepository.save(e).getId();
    }

}
