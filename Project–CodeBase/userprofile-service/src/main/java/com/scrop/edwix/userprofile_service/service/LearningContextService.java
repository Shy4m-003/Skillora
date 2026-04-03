package com.scrop.edwix.userprofile_service.service;

import com.scrop.edwix.userprofile_service.entity.learningcontext.LearningContextDocument;
import com.scrop.edwix.userprofile_service.model.learning_context.LearningContextDto;

public interface LearningContextService {
    LearningContextDto saveOrUpdate(LearningContextDto dto);
}
