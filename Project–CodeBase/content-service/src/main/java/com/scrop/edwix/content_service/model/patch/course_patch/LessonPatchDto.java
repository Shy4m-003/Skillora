package com.scrop.edwix.content_service.model.patch.course_patch;

import com.scrop.edwix.content_service.enums.PatchAction;
import com.scrop.edwix.content_service.model.course.ExternalResource;
import lombok.Data;

import java.util.List;

@Data
public class LessonPatchDto {
    private String title;
    private String content;
    private List<ExternalResource> resources;
}
