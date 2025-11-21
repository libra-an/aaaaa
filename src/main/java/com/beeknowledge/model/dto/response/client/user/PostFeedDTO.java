package com.beeknowledge.model.dto.response.client.user;

import com.beeknowledge.entity.Post;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
// ... (import các DTO khác nếu cần, như TagDTO, MediaDTO...)

@Getter
@Setter
@NoArgsConstructor
public class PostFeedDTO {
    private UUID id;
    private String title;
    private String content; // (Nội dung tóm tắt)
    private String slug;
    private String thumbnail;
    // private List<MediaDTO> mediaList;
    // private List<TagDTO> tags;
    // private String category;
    private Integer viewCount;
    private String status;
    private LocalDateTime createdAt;
    // Constructor để map từ Entity
    public PostFeedDTO(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        if (post.getContent() != null && post.getContent().length() > 3000) {
            this.content = post.getContent().substring(0, 3000) + "...";
        } else {
            this.content = post.getContent();
        }
        this.slug = post.getSlug();
        this.thumbnail = post.getThumbnailUrl();
        this.viewCount = post.getViewCount();
        this.status = post.getStatus().name();
        this.createdAt = post.getCreatedAt();
    }
}