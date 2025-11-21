package com.beeknowledge.core.user.search.related.repository;

import com.beeknowledge.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RelatedPostRepository extends JpaRepository<Post, UUID> {

    /**
     * Gợi ý theo tag (thay cho "topic").
     * Lấy các post có cùng tag (qua PostTag), loại trừ post hiện tại.
     * - tagId là Integer (theo entity Tag)
     * - postId là UUID
     */
    @Query("""
        SELECT p FROM Post p
        JOIN p.postTags pt
        WHERE pt.tag.id = :tagId
          AND p.id <> :postId
        ORDER BY p.createdAt DESC
    """)
    List<Post> findRelatedPostsByTag(@Param("tagId") Integer tagId,
                                     @Param("postId") UUID postId,
                                     Pageable pageable);

    /**
     * Lấy bài viết mới nhất từ những người user đang theo dõi
     * - userId là UUID của user hiện tại
     */
    @Query("""
        SELECT p FROM Post p
        WHERE p.user.id IN (
            SELECT f.id.followingId FROM Follower f WHERE f.id.followerId = :userId
        )
        ORDER BY p.createdAt DESC
    """)
    List<Post> findPostsByFollowing(@Param("userId") UUID userId, Pageable pageable);

    /**
     * Lấy bài viết "nổi bật" từ following.
     * NOTE: trong entity Post bạn gửi không có likeCount/commentCount.
     * Mình tạm xài viewCount làm chỉ số "nổi bật". Nếu bạn có bảng Like/Comment
     * hoặc đã bổ sung các trường likeCount/commentCount trong Post thì thay lại biểu thức ORDER BY.
     */
    @Query("""
        SELECT p FROM Post p
        WHERE p.user.id IN (
            SELECT f.id.followingId FROM Follower f WHERE f.id.followerId = :userId
        )
        ORDER BY COALESCE(p.viewCount, 0) DESC, p.createdAt DESC
    """)
    List<Post> findPopularPostsByFollowing(@Param("userId") UUID userId, Pageable pageable);

    /**
     * Lấy feed cho user: bao gồm bài của chính user + bài của following
     * Sắp xếp theo "độ nổi bật" rồi theo thời gian.
     * Trả về Page để dễ phân trang khi hiển thị feed.
     */
    @Query("""
        SELECT p FROM Post p
        WHERE p.user.id = :userId
           OR p.user.id IN (
               SELECT f.id.followingId FROM Follower f WHERE f.id.followerId = :userId
           )
        ORDER BY COALESCE(p.viewCount, 0) DESC, p.createdAt DESC
    """)
    Page<Post> findFeedForUser(@Param("userId") UUID userId, Pageable pageable);
}

