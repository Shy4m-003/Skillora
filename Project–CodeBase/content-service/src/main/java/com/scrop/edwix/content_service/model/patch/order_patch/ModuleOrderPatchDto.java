package com.scrop.edwix.content_service.model.patch.order_patch;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ModuleOrderPatchDto {
    private List<String> moduleIds;
}
