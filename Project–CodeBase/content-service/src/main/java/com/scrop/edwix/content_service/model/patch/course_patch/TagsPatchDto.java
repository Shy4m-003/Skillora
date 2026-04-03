package com.scrop.edwix.content_service.model.patch.course_patch;

import lombok.Data;

import java.util.Set;

@Data
public class TagsPatchDto {
    private Set<String> add;
    private Set<String> remove;
}
