package com.beeknowledge.repository;

import com.beeknowledge.entity.UserTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * UserTag Repository
 */
@Repository
public interface UserTagRepository extends JpaRepository<UserTag, UserTag.UserTagId> {

    /**
     * Lấy tất cả tags mà user quan tâm
     */
    @Query("SELECT ut FROM UserTag ut JOIN FETCH ut.tag WHERE ut.user.id = :userId")
    List<UserTag> findByUserId(@Param("userId") UUID userId);

    /**
     * Lấy tất cả users quan tâm đến 1 tag
     */
    @Query("SELECT ut FROM UserTag ut JOIN FETCH ut.user WHERE ut.tag.id = :tagId")
    List<UserTag> findByTagId(@Param("tagId") Integer tagId);

    /**
     * Check user có quan tâm tag này không
     */
    @Query("SELECT CASE WHEN COUNT(ut) > 0 THEN true ELSE false END " +
            "FROM UserTag ut WHERE ut.user.id = :userId AND ut.tag.id = :tagId")
    boolean existsByUserIdAndTagId(
            @Param("userId") UUID userId,
            @Param("tagId") Integer tagId
    );

    /**
     * Xóa tag khỏi danh sách quan tâm của user
     */
    void deleteByUserIdAndTagId(UUID userId, Integer tagId);

    /**
     * Xóa tất cả tags của user
     */
    void deleteByUserId(UUID userId);
}