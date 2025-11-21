package com.beeknowledge.repository;

import com.beeknowledge.entity.Post;
import com.beeknowledge.entity.Share;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Share Repository
 */
@Repository
public interface ShareRepository extends JpaRepository<Share, UUID> {
    List<Share> findByPostIdOrderBySharedAtDesc(UUID postId);
    List<Share> findByUserIdOrderBySharedAtDesc(UUID userId);
    long countByPostId(UUID postId);
    long countByPostIdAndPlatform(UUID postId, String platform);

    @Query("SELECT s.post FROM Share s WHERE s.user.id = :userId ORDER BY s.sharedAt DESC")
    List<Post> findSharedPostsByUserId(UUID userId);
}