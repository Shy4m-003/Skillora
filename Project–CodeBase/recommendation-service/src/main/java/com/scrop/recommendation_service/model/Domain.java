package com.scrop.recommendation_service.model;

import lombok.Data;

import java.util.List;

@Data
public class Domain {
    private String id;
    private String name;
    private DomainDescription description;
    private List<DomainSkill> skills;
}
