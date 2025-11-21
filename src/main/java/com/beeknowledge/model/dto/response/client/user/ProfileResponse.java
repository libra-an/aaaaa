package com.beeknowledge.model.dto.response.client.user;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class ProfileResponse {
    private UUID id;
    private String email;
    private String fullName;
    private String mssv;
    private String phoneNumber;
    private String bio;
    private String profileImageUrl;
    private String role;
    private Integer totalPoints;
    private Boolean profileCompleted;

    // Nested objects
    private CampusInfo campus;
    private CourseInfo course;
    private SpecializationInfo specialization;

    private LocalDateTime createdAt;
    private LocalDateTime profileCompletedAt;

    @Data
    @Builder
    public static class CampusInfo {
        private Integer id;
        private String name;
        private String address;
    }

    @Data
    @Builder
    public static class CourseInfo {
        private Integer id;
        private String name;
        private Integer startYear;
    }

    @Data
    @Builder
    public static class SpecializationInfo {
        private Integer id;
        private String name;
        private String slug;
    }
}