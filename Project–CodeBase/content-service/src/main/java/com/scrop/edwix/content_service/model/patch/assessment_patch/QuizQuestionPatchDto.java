package com.scrop.edwix.content_service.model.patch.assessment_patch;

import com.scrop.edwix.content_service.enums.PatchAction;
import lombok.Data;

import java.util.List;

@Data
public class QuizQuestionPatchDto {
    private PatchAction action;

    private String questionId; // required for UPDATE / REMOVE

    private String question;
    private List<String> options;
    private Integer correctOptionIndex;
    private Integer marks;
}
