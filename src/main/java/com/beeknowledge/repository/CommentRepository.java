package com.beeknowledge.repository;

import com.beeknowledge.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Comment Repository
 */
@Repository
public interface CommentRepository extends JpaRepository<Comment, UUID> {

    /**
     * Lấy comments gốc của 1 post (không phải replies)
     */
    Page<Comment> findByPostIdAndParentCommentIsNullOrderByCreatedAtDesc(
            UUID postId,
            Pageable pageable
    );

    /**
     * Lấy replies của 1 comment
     */
    List<Comment> findByParentCommentIdOrderByCreatedAtAsc(UUID parentCommentId);

    /**
     * Lấy comments của 1 user
     */
    Page<Comment> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);

    /**
     * Đếm số comments của 1 post (bao gồm cả replies)
     */
    long countByPostId(UUID postId);

    /**
     * Đếm số replies của 1 comment
     */
    long countByParentCommentId(UUID parentCommentId);

    /**
     * Lấy comments với user info (JOIN FETCH)
     */
    @Query("SELECT c FROM Comment c JOIN FETCH c.user WHERE c.post.id = :postId " +
            "AND c.parentComment IS NULL ORDER BY c.createdAt DESC")
    List<Comment> findRootCommentsWithUser(@Param("postId") UUID postId);
}