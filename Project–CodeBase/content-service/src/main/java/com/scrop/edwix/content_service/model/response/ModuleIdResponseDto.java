package com.scrop.edwix.content_service.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ModuleIdResponseDto {

    private String moduleId;
    private int order;
}
