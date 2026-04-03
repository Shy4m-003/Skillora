package com.scrop.edwix.content_service.model.patch.assessment_patch;

import com.scrop.edwix.content_service.enums.PatchAction;
import lombok.Data;

import java.util.List;

@Data
public class QuizPatchDto {
    private PatchAction action;

    private String quizId; // required for UPDATE / REMOVE

    private String title;
    private String description;

    private List<QuizQuestionPatchDto> questions;
}
