package com.scrop.knowledge_center_service.entity.mapping;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "module_assessments")
@Data
public class ModuleAssessmentMapEntity {
    @Id
    private UUID id;

    private String moduleId;
    private UUID assessmentId;
}
