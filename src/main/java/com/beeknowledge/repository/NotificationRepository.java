package com.beeknowledge.repository;

import com.beeknowledge.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Notification Repository
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    /**
     * Lấy notifications của user (có phân trang)
     */
    Page<Notification> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);

    /**
     * Lấy unread notifications của user
     */
    Page<Notification> findByUserIdAndIsReadFalseOrderByCreatedAtDesc(
            UUID userId,
            Pageable pageable
    );

    /**
     * Đếm số unread notifications
     */
    long countByUserIdAndIsReadFalse(UUID userId);

    /**
     * Đánh dấu tất cả notifications của user là đã đọc
     */
    @Modifying
    @Query("UPDATE Notification n SET n.isRead = true WHERE n.user.id = :userId AND n.isRead = false")
    void markAllAsReadByUserId(@Param("userId") UUID userId);

    /**
     * Xóa tất cả notifications của user
     */
    void deleteByUserId(UUID userId);
}