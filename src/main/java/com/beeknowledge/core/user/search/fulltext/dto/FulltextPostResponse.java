package com.beeknowledge.core.user.search.fulltext.dto;

import com.beeknowledge.entity.Post;
import com.beeknowledge.model.enums.PostStatus;
import com.beeknowledge.model.enums.PostType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FulltextPostResponse {

    private String id;
    private String title;
    private String slug;
    private String category;
    private String content;
    private String thumbnailUrl;
    private Integer viewCount;
    private Boolean isPinned;
    private PostType postType;
    private PostStatus status;
    private LocalDateTime publishedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private AuthorDto author;

    private Double score;  // Điểm fulltext search



    // 👇 Thêm 3 trường mới
    private Integer likeCount;
    private Integer commentCount;
    private List<String> tags;   // Hoặc List<TagResponse> nếu bạn muốn hiển thị nhiều thông tin hơn

    @Data
    public static class AuthorDto {
        private String id;
        private String fullName;
        private String profileImageUrl;
        private int postCount;
    }

    public FulltextPostResponse(Post post, Double score) {
        this.id = post.getId().toString();
        this.title = post.getTitle();
        this.content = post.getContent();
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
        this.score = score;


        // ✅ Đếm số like
        this.likeCount = (post.getLikes() != null) ? post.getLikes().size() : 0;

        // ✅ Đếm số comment
        this.commentCount = (post.getComments() != null) ? post.getComments().size() : 0;

        // ✅ Lấy danh sách tag (chỉ lấy tên hoặc slug)
        if (post.getPostTags() != null && !post.getPostTags().isEmpty()) {
            this.tags = post.getPostTags().stream()
                    .map(pt -> pt.getTag().getName()) // hoặc getSlug()
                    .toList();
        } else {
            this.tags = List.of();
        }
    }
}

