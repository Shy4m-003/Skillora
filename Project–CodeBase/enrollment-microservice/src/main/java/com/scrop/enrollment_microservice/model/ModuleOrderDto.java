package com.scrop.enrollment_microservice.model;

import lombok.Data;

@Data
public class ModuleOrderDto {
    private String moduleId;
    private Integer sequenceOrder;
}
