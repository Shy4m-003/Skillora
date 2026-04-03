package com.scrop.edwix.userprofile_service.model.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EditCredDto {
    private String newPassword;
    private String existingPassword;
}
