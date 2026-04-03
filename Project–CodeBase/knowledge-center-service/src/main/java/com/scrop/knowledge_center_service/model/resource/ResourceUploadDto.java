package com.scrop.knowledge_center_service.model.resource;

import com.scrop.knowledge_center_service.enums.ResourceType;
import lombok.Data;

@Data
public class ResourceUploadDto {

    private String title;
    private String description;
    private ResourceType resourceType;
    private String url;
    private Integer durationSeconds;

}
