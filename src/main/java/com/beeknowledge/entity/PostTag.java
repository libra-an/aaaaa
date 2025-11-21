package com.beeknowledge.entity;

import com.beeknowledge.entity.base.AuditEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.BatchSize;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "post_tags", indexes = {
        @Index(name = "idx_post_tags_tag", columnList = "tag_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostTag extends AuditEntity {

    @EmbeddedId
    private PostTagId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("postId")
    @JoinColumn(name = "post_id", foreignKey = @ForeignKey(name = "fk_post_tag_post"))
    private Post post;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("tagId")
    @JoinColumn(name = "tag_id", foreignKey = @ForeignKey(name = "fk_post_tag_tag"))
    @BatchSize(size = 20)
    private Tag tag;

    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @EqualsAndHashCode
    public static class PostTagId implements Serializable {

        @Column(name = "post_id", length = 36)
        private UUID postId;

        @Column(name = "tag_id")
        private Integer tagId;
    }
}
