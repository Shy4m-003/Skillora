package com.scrop.edwix.content_service.model.patch.course_patch;

import com.scrop.edwix.content_service.enums.PatchAction;
import lombok.Data;

import java.util.List;

@Data
public class ModulePatchDto {
    private String moduleId;

    private String title;
    private String description;

    private List<String> lessonIds;
    private List<String> quizIds;
    private List<String> assignmentIds;

    private PatchAction action;
}
