package com.beeknowledge.repository;

import com.beeknowledge.entity.UserBadge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * UserBadge Repository
 */
@Repository
public interface UserBadgeRepository extends JpaRepository<UserBadge, UserBadge.UserBadgeId> {

    /**
     * Lấy tất cả badges của user
     */
    @Query("SELECT ub FROM UserBadge ub JOIN FETCH ub.badge WHERE ub.user.id = :userId " +
            "ORDER BY ub.earnedAt DESC")
    List<UserBadge> findByUserId(@Param("userId") UUID userId);

    /**
     * Check user đã có badge này chưa
     */
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END " +
            "FROM UserBadge ub WHERE ub.user.id = :userId AND ub.badge.id = :badgeId")
    boolean existsByUserIdAndBadgeId(
            @Param("userId") UUID userId,
            @Param("badgeId") Integer badgeId
    );

    /**
     * Đếm số badges user đã đạt được
     */
    long countByUserId(UUID userId);
}