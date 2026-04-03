package com.scrop.knowledge_center_service.model.patch;

import com.scrop.knowledge_center_service.enums.ResourceType;
import lombok.Data;

import java.util.UUID;

@Data
public class ResourceUploadPatchDto {
    private UUID resourceId;
    private String title;
    private String description;
    private ResourceType resourceType;
    private String url;
    private Integer durationSeconds;
}
