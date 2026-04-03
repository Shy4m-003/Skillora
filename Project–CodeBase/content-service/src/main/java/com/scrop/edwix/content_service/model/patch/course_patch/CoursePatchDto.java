package com.scrop.edwix.content_service.model.patch.course_patch;

import com.scrop.edwix.content_service.enums.CourseLevel;
import lombok.Data;

import java.util.List;

@Data
public class CoursePatchDto {
    private String title;
    private String description;
    private CourseLevel level;
    private TagsPatchDto tags;
    private List<ModulePatchDto> modules;
}
