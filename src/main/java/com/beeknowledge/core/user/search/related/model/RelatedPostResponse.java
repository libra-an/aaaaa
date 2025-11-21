package com.beeknowledge.core.user.search.related.model;


import com.beeknowledge.entity.Post;
import com.beeknowledge.entity.PostTag;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RelatedPostResponse {

    private UUID id;
    private String title;
    private String slug;
    private String category;
    private String content;
    private String thumbnailUrl;
    private Integer viewCount;
    private Boolean isPinned;
    private String postType;
    private String status;
    private LocalDateTime publishedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private AuthorResponse author;
    private Double score;
    private Integer likeCount;
    private Integer commentCount;
    private List<String> tags;

    public RelatedPostResponse(Post post) {
        this(post, null);
    }

    public RelatedPostResponse(Post post, Double score) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.slug = post.getSlug();
        this.category = post.getCategory();
        this.content = post.getContent();
        this.thumbnailUrl = post.getThumbnailUrl();
        this.viewCount = post.getViewCount();
        this.isPinned = post.getIsPinned();
        this.postType = post.getPostType().name();
        this.status = post.getStatus().name();
        this.publishedAt = post.getPublishedAt();
        this.createdAt = post.getCreatedAt();
        this.updatedAt = post.getUpdatedAt();

        // Tác giả
        if (post.getUser() != null) {
            this.author = AuthorResponse.builder()
                    .id(post.getUser().getId())
                    .fullName(post.getUser().getFullName())
                    .profileImageUrl(post.getUser().getProfileImageUrl())
                    .postCount(
                            post.getUser().getPosts() != null
                                    ? post.getUser().getPosts().size()
                                    : 0
                    )
                    .build();
        }

        this.score = score;

        // Đếm like/comment
        this.likeCount = post.getLikes() != null ? post.getLikes().size() : 0;
        this.commentCount = post.getComments() != null ? post.getComments().size() : 0;

        // Danh sách tag
        this.tags = post.getPostTags() != null
                ? post.getPostTags().stream()
                .map(pt -> pt.getTag().getName())
                .collect(Collectors.toList())
                : List.of();
    }
}

