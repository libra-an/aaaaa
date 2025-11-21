package com.beeknowledge.model.dto.response;

// package com.beeknowledge.model.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Data
@Builder
public class PostSearchResponse {
    private String postId;
    private String title;
    private String slug;
    private String thumbnailUrl;
    private Integer viewCount;
    private String publishedTimeAgo;
    private Long commentCount;
    private Long likeCount;
    private String authorName;
    private String authorProfileUrl;
    private String authorSpecialization;
    private String authorRole;

    // Tags
    private List<TagResponse> tags;
    public static String calculateTimeAgo(LocalDateTime publishedAt) {
        if (publishedAt == null) return "Unknown";
        LocalDateTime now = LocalDateTime.now();
        long hours = ChronoUnit.HOURS.between(publishedAt, now);
        long days = ChronoUnit.DAYS.between(publishedAt, now);
        long weeks = ChronoUnit.WEEKS.between(publishedAt, now);

        if (hours < 24) return hours + " giờ trước";
        if (days < 7) return days + " ngày trước";
        if (weeks < 4) return weeks + " tuần trước";
        return publishedAt.toLocalDate().toString();
    }
}

