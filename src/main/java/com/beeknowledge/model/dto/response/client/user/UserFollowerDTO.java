package com.beeknowledge.model.dto.response.client.user;

import com.beeknowledge.entity.User;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserFollowerDTO {
    private UUID id;
    private String fullName;
    private String profileImageUrl;
    private String mssv;
    private String nameSpecialization;

    public UserFollowerDTO(User user) {
        this.id = user.getId();
        this.fullName = user.getFullName();
        this.profileImageUrl = user.getProfileImageUrl();
        this.mssv = user.getMssv();
        this.nameSpecialization = user.getSpecialization() != null
                ? user.getSpecialization().getName()
                : null;
    }
}