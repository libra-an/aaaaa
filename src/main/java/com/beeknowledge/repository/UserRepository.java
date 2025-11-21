package com.beeknowledge.repository;

import com.beeknowledge.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * User Repository
 * <p>
 * Interface này extends JpaRepository
 * Spring Data JPA tự động implement các methods:
 * - findById(), findAll(), save(), delete()...
 */
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    /**
     * Tìm user theo email
     * Dùng cho login
     */
    Optional<User> findByEmail(String email);

    /**
     * Check email đã tồn tại chưa
     * Dùng cho validation khi đăng ký
     */
    boolean existsByEmail(String email);

    /**
     * Check MSSV đã tồn tại chưa
     */
    boolean existsByMssv(String mssv);

    /**
     * Tìm user theo phone number
     */
    Optional<User> findByPhoneNumber(String phoneNumber);

    /**
     * Check phone number đã tồn tại chưa
     */
    boolean existsByPhoneNumber(String phoneNumber);

    Optional<User> findByMssv(String mssv);

    @Modifying
    @Query("UPDATE User u SET u.lastLoginAt = :loginTime WHERE u.id = :userId")
    void updateLastLogin(@Param("userId") UUID userId, @Param("loginTime") LocalDateTime loginTime);

}