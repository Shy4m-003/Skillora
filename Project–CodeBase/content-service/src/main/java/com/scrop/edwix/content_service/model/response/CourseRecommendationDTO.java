package com.scrop.edwix.content_service.model.response;

import com.scrop.edwix.content_service.enums.CourseLevel;
import com.scrop.edwix.content_service.model.course.ModuleDto;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class CourseRecommendationDTO {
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
