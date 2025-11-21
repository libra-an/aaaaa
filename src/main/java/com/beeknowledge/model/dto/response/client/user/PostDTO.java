package com.beeknowledge.model.dto.response.client.user;

import com.beeknowledge.entity.Post;
import com.beeknowledge.model.enums.PostStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
public class PostDTO {
    private UUID id;
    private String title;
    private String content;
    private String slug;
    private Integer viewCount;
    private String category;
    private String thumbnail;
    private PostStatus status;
    private LocalDateTime createdAt;
    private List<TagDTO> tags;
    private List<PostMediaDTO> mediaList;
    public PostDTO(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.content = post.getContent();
        this.slug = post.getSlug();
        this.viewCount = post.getViewCount();
        this.category = post.getCategory();
        this.thumbnail = post.getThumbnailUrl();
        this.status = post.getStatus();
        this.createdAt = post.getCreatedAt();
        if (post.getPostTags() != null) {
            this.tags = post.getPostTags().stream()
                    .map(postTag -> new TagDTO(postTag.getTag()))
                    .collect(Collectors.toList());
        }
        if (post.getPostMediaList() != null) {
            this.mediaList = post.getPostMediaList().stream()
                    .map(PostMediaDTO::new)
                    .collect(Collectors.toList());
        }
    }
}