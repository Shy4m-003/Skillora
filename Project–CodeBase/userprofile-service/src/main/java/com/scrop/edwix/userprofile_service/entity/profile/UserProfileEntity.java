package com.scrop.edwix.userprofile_service.entity.profile;

import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "PROFILE_INFORMATION(USER)"
)
public class UserProfileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(nullable = false, unique = true)
    private UserCredentialsEntity userCredentials;

    private String fullName;
    private String institution;
    private String profileImageUrl;

}
