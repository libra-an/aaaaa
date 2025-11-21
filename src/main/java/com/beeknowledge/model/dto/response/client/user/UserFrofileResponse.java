package com.beeknowledge.model.dto.response.client.user;

import com.beeknowledge.entity.User;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserFrofileResponse {
    private UUID id;
    private String email;
        private String fullName;
        private String mssv;
        private String phoneNumber;
        private String bio;
        private String profileImageUrl;
        private String role;
        private Integer totalPoints;
        private String nameCampus;
        private String nameCourse;
        private String nameSpecialization;
    private LocalDateTime createdAt;
    private LocalDateTime profileCompletedAt;
    private Long followersCount;
    private Long followingCount;
    private Boolean isFollowing;

    private Long contributionScore;
    private Long postCount;

    public UserFrofileResponse(User user,Long followersCount, Long followingCount){
        this.id = user.getId();
        this.email = user.getEmail();
        this.fullName = user.getFullName();
        this.mssv = user.getMssv();
        this.phoneNumber = user.getPhoneNumber();
        this.bio = user.getBio();
        this.profileImageUrl = user.getProfileImageUrl();
        this.role = user.getRole().toString();
        this.totalPoints = user.getTotalPoints();
        this.nameCampus = user.getCampus().getName();
        this.nameCourse = user.getCourse().getName();
        this.nameSpecialization = user.getSpecialization().getName();
        this.followersCount = followersCount;
        this.followingCount = followingCount;
        this.isFollowing = null;
    }
}
