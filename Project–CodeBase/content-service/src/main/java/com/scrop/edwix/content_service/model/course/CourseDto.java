package com.scrop.edwix.content_service.model.course;

import com.scrop.edwix.content_service.enums.CourseLevel;
import com.scrop.edwix.content_service.enums.CourseStatus;
import com.scrop.edwix.content_service.model.analytics.RankingSnapshotDto;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.Set;

@Getter
@Setter
public class CourseDto {

    private String tutorId;
    private String title;
    private String domain;
    private String description;
    private String language;
    private CourseLevel level;// BEGINNER / INTERMEDIATE / ADVANCED
    private Set<String> tags;
    private List<ModuleDto> modules;

    private CourseStatus status; // completion, rating, etc
}
