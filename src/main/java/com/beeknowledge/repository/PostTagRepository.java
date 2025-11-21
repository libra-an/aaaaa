// ========== PostTagRepository.java ==========
package com.beeknowledge.repository;

import com.beeknowledge.entity.PostTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PostTagRepository extends JpaRepository<PostTag, Long> {

    /**
     * Tìm tất cả PostTag theo postId
     */
    List<PostTag> findByPostId(UUID postId);

    /**
     * Tìm tất cả PostTag theo danh sách postIds (batch query)
     * Dùng để tránh N+1 problem khi load tags cho nhiều posts
     */
    @Query("SELECT pt FROM PostTag pt " +
            "JOIN FETCH pt.tag " +
            "WHERE pt.post.id IN :postIds")
    List<PostTag> findByPostIdIn(@Param("postIds") List<UUID> postIds);

    /**
     * Đếm số tag của một post
     */
    int countByPostId(UUID postId);

    /**
     * Xóa tất cả tags của một post
     */
    void deleteByPostId(UUID postId);
}