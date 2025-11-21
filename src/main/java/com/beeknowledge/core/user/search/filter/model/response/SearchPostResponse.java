package com.beeknowledge.core.user.search.filter.model.response;

import com.beeknowledge.entity.Post;
import com.beeknowledge.model.enums.PostStatus;
import com.beeknowledge.model.enums.PostType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SearchPostResponse {

    private UUID id;

    private String title;

    private String slug;

    private String category;

    private String thumbnailUrl;

    private Integer viewCount;

    private Boolean isPinned;

    private PostType postType;

    private PostStatus status;

    private LocalDateTime publishedAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private UUID authorId;
    private String authorName;
    private String authorProfileImageUrl;

    private Double score;             // Điểm fulltext search (có thể null)


    public SearchPostResponse(Post post) {
        this(post, null);
    }


    public SearchPostResponse(Post post, Double score) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.slug = post.getSlug();
        this.category = post.getCategory();
        this.thumbnailUrl = post.getThumbnailUrl();
        this.viewCount = post.getViewCount() != null ? post.getViewCount() : 0;
        this.isPinned = post.getIsPinned();
        this.postType = post.getPostType();
        this.status = post.getStatus();
        this.publishedAt = post.getPublishedAt();
        this.createdAt = post.getCreatedAt();
        this.updatedAt = post.getUpdatedAt();

        if (post.getUser() != null) {
            this.authorId = post.getUser().getId();
            this.authorName = post.getUser().getFullName();
            this.authorProfileImageUrl = post.getUser().getProfileImageUrl();
        }

        this.score = score;
    }


}
