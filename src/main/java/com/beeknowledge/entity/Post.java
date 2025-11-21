package com.beeknowledge.entity;

import com.beeknowledge.entity.base.PrimaryEntity;
import com.beeknowledge.model.enums.PostType;
import com.beeknowledge.model.enums.PostStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "posts", indexes = {
        @Index(name = "idx_post_user", columnList = "user_id"),
        @Index(name = "idx_post_created", columnList = "created_at"),
        @Index(name = "idx_post_category", columnList = "category"),
        @Index(name = "idx_post_status_created", columnList = "status, created_at"),
        @Index(name = "idx_post_deleted", columnList = "deleted_at"),
        @Index(name = "idx_post_user_created", columnList = "user_id, created_at")
})
@Where(clause = "deleted_at IS NULL")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post extends PrimaryEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_post_user"))
    private User user;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "slug", unique = true, length = 300)
    private String slug;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(name = "post_type", nullable = false, length = 20)
    @Builder.Default
    private PostType postType = PostType.TEXT;

    @Column(name = "thumbnail_url", length = 500)
    private String thumbnailUrl;

    @Column(name = "view_count", nullable = false)
    @Builder.Default
    private Integer viewCount = 0;

    @Column(name = "category", length = 100)
    private String category;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private PostStatus status = PostStatus.PUBLISHED;

    @Column(name = "is_pinned", nullable = false)
    @Builder.Default
    private Boolean isPinned = false;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    // Quan hệ với Like
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Like> likes = new ArrayList<>();

    // Quan hệ với Comment
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments = new ArrayList<>();

    // Quan hệ với Major (nếu cần Post liên kết với nhiều Major)
    @ManyToMany
    @JoinTable(
            name = "post_majors",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "major_id")
    )
    private Set<Major> majors = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_post_subject"))
    private Subject subject;


    public void publish() {
        this.status = PostStatus.PUBLISHED;
        if (this.publishedAt == null) {
            this.publishedAt = LocalDateTime.now();
        }
    }

    public void setToDraft() {
        this.status = PostStatus.DRAFT;
    }

    public void pin() {
        this.isPinned = true;
    }

    public void unpin() {
        this.isPinned = false;
    }

    public void incrementViewCount() {
        this.viewCount++;
    }

    @OneToMany(mappedBy = "post", fetch = FetchType.LAZY)
    @BatchSize(size = 20)
    @Builder.Default
    private Set<PostTag> postTags = new HashSet<>();

    @OneToMany(mappedBy = "post", fetch = FetchType.LAZY)
    @BatchSize(size = 20)
    @Builder.Default
    private Set<PostMedia> postMediaList = new HashSet<>();
}
