package com.scrop.edwix.content_service.model.response;

import lombok.Data;

import java.util.List;

@Data
public class CourseDtoResponse {
    private String courseId;
    private List<ModuleIdResponseDto> modules;
}
