package com.scrop.edwix.userprofile_service.model.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EditEmailDto {
    private String newEmailId;
    private String password;
}
