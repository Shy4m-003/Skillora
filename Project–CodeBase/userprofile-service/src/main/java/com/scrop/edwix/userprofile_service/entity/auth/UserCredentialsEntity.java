package com.scrop.edwix.userprofile_service.entity.auth;

import com.scrop.edwix.userprofile_service.entity.profile.UserProfileEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "USER_CREDENTIALS"
)
public class UserCredentialsEntity {
    @Id
    @GeneratedValue(
            strategy = GenerationType.AUTO
    )
    private Long id;
    private String emailId;
    private String passwordHash;
    private boolean active;
    @OneToOne(mappedBy = "userCredentials")
    private UserProfileEntity userProfileEntity;
}
