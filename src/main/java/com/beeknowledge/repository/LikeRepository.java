package com.beeknowledge.repository;

import com.beeknowledge.entity.Like;
import com.beeknowledge.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Like Repository
 */
@Repository
public interface LikeRepository extends JpaRepository<Like, UUID> {
    boolean existsByUserIdAndPostId(UUID userId, UUID postId);
    boolean existsByUserIdAndCommentId(UUID userId, UUID commentId);
    Optional<Like> findByUserIdAndPostId(UUID userId, UUID postId);
    Optional<Like> findByUserIdAndCommentId(UUID userId, UUID commentId);
    long countByPostId(UUID postId);
    long countByCommentId(UUID commentId);
    void deleteByUserIdAndPostId(UUID userId, UUID postId);
    void deleteByUserIdAndCommentId(UUID userId, UUID commentId);
    List<Like> findByUser_IdAndPostIsNotNull(UUID userId);
    @Query("SELECT l.post FROM Like l WHERE l.user.id = :userId AND l.post IS NOT NULL")
    List<Post> findLikedPostsByUserId(UUID userId);
    long countByPost_UserId(UUID userId);
}