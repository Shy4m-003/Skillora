package com.scrop.enrollment_microservice.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UnlockNextModuleResponse {
    private boolean success;
    private String message;
}
