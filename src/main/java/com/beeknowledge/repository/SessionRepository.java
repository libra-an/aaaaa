package com.beeknowledge.repository;

import com.beeknowledge.entity.Session;
import com.beeknowledge.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SessionRepository extends JpaRepository<Session, UUID> {

    // Tìm tất cả sessions của 1 user
    @Query("SELECT s FROM Session s WHERE s.user.id = :userId AND s.deletedAt IS NULL ORDER BY s.lastActiveAt DESC")
    List<Session> findByUserId(@Param("userId") UUID userId);

    // Tìm sessions active (chưa expire)
    @Query("SELECT s FROM Session s WHERE s.user.id = :userId AND s.expiresAt > :now AND s.deletedAt IS NULL")
    List<Session> findActiveSessionsByUserId(@Param("userId") UUID userId, @Param("now") LocalDateTime now);

    // Update last active time
    @Modifying
    @Query("UPDATE Session s SET s.lastActiveAt = :now WHERE s.id = :sessionId")
    void updateLastActive(@Param("sessionId") UUID sessionId, @Param("now") LocalDateTime now);

    // Xóa sessions đã expire
    @Modifying
    @Query("UPDATE Session s SET s.deletedAt = :now WHERE s.expiresAt < :now AND s.deletedAt IS NULL")
    void deleteExpiredSessions(@Param("now") LocalDateTime now);

    /**
     * Tìm session theo user ID và refresh token hash
     */
    Optional<Session> findByUserIdAndRefreshTokenHash(UUID userId, String refreshTokenHash);

    /**
     * Tìm tất cả sessions của user (chưa revoke)
     */
    List<Session> findByUserAndRevokedFalse(User user);

}