package com.scrop.edwix.content_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SkillResponseDTO {
    private String id;
    private String name;
    private String description;
}
