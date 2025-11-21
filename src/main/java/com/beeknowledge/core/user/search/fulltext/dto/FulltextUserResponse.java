package com.beeknowledge.core.user.search.fulltext.dto;

import com.beeknowledge.model.dto.response.client.user.ProfileResponse;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class FulltextUserResponse {
    private String id;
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
    private ProfileResponse.CampusInfo campus;
    private ProfileResponse.CourseInfo course;
    private ProfileResponse.SpecializationInfo specialization;

    private LocalDateTime createdAt;
    private LocalDateTime profileCompletedAt;

    private Double score;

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
