package com.scrop.recommendation_service.model;

import com.scrop.recommendation_service.enums.CourseLevel;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class RecommendedCoursesDTO {
    private String courseId;
    private String title;
    private String domain;
    private String description;
    private String language;
    private CourseLevel level;
    private Set<String> tags;
    private List<ModuleDto> modules;
    private double finalRank;
}
