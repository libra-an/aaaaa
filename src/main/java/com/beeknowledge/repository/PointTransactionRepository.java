package com.beeknowledge.repository;

import com.beeknowledge.entity.PointTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * PointTransaction Repository
 */
@Repository
public interface PointTransactionRepository extends JpaRepository<PointTransaction, Long> {

    /**
     * Lấy lịch sử điểm của user (có phân trang)
     */
    Page<PointTransaction> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);

    /**
     * Lấy transactions theo action type
     */
    List<PointTransaction> findByActionTypeOrderByCreatedAtDesc(String actionType);

    /**
     * Tính tổng điểm của user
     */
    @Query("SELECT COALESCE(SUM(pt.pointsChange), 0) FROM PointTransaction pt WHERE pt.user.id = :userId")
    Integer calculateTotalPointsByUserId(@Param("userId") UUID userId);

    /**
     * Lấy top users theo điểm (leaderboard)
     */
    @Query("SELECT pt.user.id, SUM(pt.pointsChange) as totalPoints FROM PointTransaction pt " +
            "GROUP BY pt.user.id ORDER BY totalPoints DESC")
    List<Object[]> findTopUsersByPoints(Pageable pageable);
}