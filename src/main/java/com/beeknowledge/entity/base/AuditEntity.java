package com.beeknowledge.entity.base;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Audit Entity - Base class cho các entity cần tracking thời gian
 *
 * Chứa:
 * - createdAt: Thời điểm tạo
 * - updatedAt: Thời điểm cập nhật lần cuối
 *
 * Các entity khác sẽ extends class này để tự động có 2 fields trên
 *
 * NOTE: Cần enable JPA Auditing trong config
 */
@MappedSuperclass  // Không tạo table riêng, chỉ là base class
@EntityListeners(AuditingEntityListener.class)  // Lắng nghe sự kiện để tự động set thời gian
@Getter
@Setter
public abstract class AuditEntity {

    /**
     * Thời điểm tạo entity
     * Tự động set khi insert vào database
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Thời điểm cập nhật lần cuối
     * Tự động update mỗi khi entity được save
     */
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Hook lifecycle - Tự động set thời gian trước khi persist
     * Backup cho trường hợp AuditingEntityListener không hoạt động
     */
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (updatedAt == null) {
            updatedAt = LocalDateTime.now();
        }
    }

    /**
     * Hook lifecycle - Tự động update thời gian trước khi update
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

/**
 * Để enable JPA Auditing, thêm vào main Application class:
 *
 * @SpringBootApplication
 * @EnableJpaAuditing  // Bật JPA Auditing
 * public class BeeKnowledgeApplication {
 *     public static void main(String[] args) {
 *         SpringApplication.run(BeeKnowledgeApplication.class, args);
 *     }
 * }
 *
 * Cách sử dụng:
 *
 * @Entity
 * public class User extends AuditEntity {
 *     // Tự động có createdAt và updatedAt
 *     // Không cần khai báo lại
 * }
 */