package com.beeknowledge.repository;

import com.beeknowledge.entity.PostMedia;
import com.beeknowledge.model.enums.MediaType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * PostMedia Repository
 */
@Repository
public interface PostMediaRepository extends JpaRepository<PostMedia, UUID> {

    /**
     * Lấy tất cả media của 1 post (theo thứ tự)
     */
    List<PostMedia> findByPostIdOrderByOrderIndexAsc(UUID postId);

    /**
     * Lấy media theo type
     */
    List<PostMedia> findByPostIdAndMediaType(UUID postId, MediaType mediaType);

    /**
     * Xóa tất cả media của post
     */
    void deleteByPostId(UUID postId);
}