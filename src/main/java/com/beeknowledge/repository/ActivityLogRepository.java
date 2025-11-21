package com.beeknowledge.repository;

import com.beeknowledge.entity.ActivityLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * ActivityLog Repository
 */
@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

    /**
     * Lấy logs của 1 user (có phân trang)
     */
    Page<ActivityLog> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);

    /**
     * Lấy logs theo action type
     */
    List<ActivityLog> findByActionTypeOrderByCreatedAtDesc(String actionType);

    /**
     * Lấy logs theo target entity
     */
    @Query("SELECT al FROM ActivityLog al WHERE al.targetEntityType = :entityType " +
            "AND al.targetEntityId = :entityId ORDER BY al.createdAt DESC")
    List<ActivityLog> findByTargetEntity(
            @Param("entityType") String entityType,
            @Param("entityId") UUID entityId
    );

    /**
     * Lấy logs trong khoảng thời gian
     */
    @Query("SELECT al FROM ActivityLog al WHERE al.createdAt BETWEEN :startDate AND :endDate " +
            "ORDER BY al.createdAt DESC")
    List<ActivityLog> findByDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}