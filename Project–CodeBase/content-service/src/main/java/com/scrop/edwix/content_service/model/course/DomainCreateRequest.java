package com.scrop.edwix.content_service.model.course;

import com.scrop.edwix.content_service.entity.content.DomainDescription;
import lombok.Data;

import java.util.List;
@Data
public class DomainCreateRequest {
    private String name;
    private DomainDescription description;
    private List<DomainSkillDto> skills;
}
