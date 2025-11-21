package com.beeknowledge.entity;

import com.beeknowledge.entity.base.PrimaryEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "likes",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_post_like", columnNames = {"user_id", "post_id"}),
                @UniqueConstraint(name = "uk_user_comment_like", columnNames = {"user_id", "comment_id"})
        },
        indexes = {
                @Index(name = "idx_like_post", columnList = "post_id"),
                @Index(name = "idx_like_comment", columnList = "comment_id"),
                @Index(name = "idx_like_user", columnList = "user_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Like extends PrimaryEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_like_user"))
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", foreignKey = @ForeignKey(name = "fk_like_post"))
    private Post post;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comment_id", foreignKey = @ForeignKey(name = "fk_like_comment"))
    private Comment comment;

    public boolean isPostLike() {
        return post != null;
    }

    public boolean isCommentLike() {
        return comment != null;
    }
}
