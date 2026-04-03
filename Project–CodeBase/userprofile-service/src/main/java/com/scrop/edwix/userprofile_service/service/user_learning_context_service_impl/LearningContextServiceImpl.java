package com.scrop.edwix.userprofile_service.service.user_learning_context_service_impl;


import com.scrop.edwix.userprofile_service.converter.UserLearningContextConverter;
import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import com.scrop.edwix.userprofile_service.entity.learningcontext.LearningContextDocument;
import com.scrop.edwix.userprofile_service.exceptions.UserNotFoundException;
import com.scrop.edwix.userprofile_service.model.learning_context.LearningContextDto;
import com.scrop.edwix.userprofile_service.repository.jpa.UserCredentialsRepository;
import com.scrop.edwix.userprofile_service.repository.mongo.UserLearningContextRepository;
import com.scrop.edwix.userprofile_service.service.LearningContextService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LearningContextServiceImpl implements LearningContextService {

    @Autowired
    private UserCredentialsRepository userCredentialsRepository;
    @Autowired
    private UserLearningContextRepository userLearningContextRepository;
    @Autowired
    private UserLearningContextConverter userLearningContextConverter;


    @Override
    public LearningContextDto saveOrUpdate(LearningContextDto dto) {
        UserCredentialsEntity entity = userCredentialsRepository.findById(dto.getUserCredentialId()).orElseThrow(() -> new UserNotFoundException("User not found"));
        Optional<LearningContextDocument> existingDocument = userLearningContextRepository.findByUserCredentialId(dto.getUserCredentialId());
        LearningContextDocument savedDoc;
        if(existingDocument.isPresent()){
            LearningContextDocument document = getLearningContextDocument(dto, existingDocument);
            savedDoc = userLearningContextRepository.save(document);
        }else{
            LearningContextDocument newLearningInfo = userLearningContextConverter.toEntity(dto);
            newLearningInfo.setUserCredentialId(dto.getUserCredentialId());
            savedDoc = userLearningContextRepository.save(newLearningInfo);
        }
        return userLearningContextConverter.toDto(savedDoc);
    }

    private static LearningContextDocument getLearningContextDocument(LearningContextDto dto, Optional<LearningContextDocument> existingDocument) {
        LearningContextDocument document = existingDocument.get();
        document.setLearningModePreference(dto.getLearningModePreference());
        document.setTimeCommitment(dto.getTimeCommitment());
        document.setLearningPace(dto.getLearningPace());
        document.setPreferredDifficulty(dto.getPreferredDifficulty());
        return document;
    }
}
