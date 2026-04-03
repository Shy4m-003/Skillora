package com.scrop.knowledge_center_service.model.resource;

import com.scrop.knowledge_center_service.enums.AssessmentType;
import lombok.Data;

@Data
public class AssessmentMetadataDTO {
    private String assessmentId;
    private AssessmentType type;
    private Integer estimatedDurationSeconds; // tutor-defined or system-estimated
}
