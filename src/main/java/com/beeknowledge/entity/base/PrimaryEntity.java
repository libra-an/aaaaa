package com.beeknowledge.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Primary Entity - Base class cho các entity chính
 *
 * Chứa:
 * - id: UUID primary key
 * - deletedAt: Soft delete timestamp
 * - createdAt, updatedAt: Kế thừa từ AuditEntity
 *
 * Các entity như User, Post, Comment sẽ extends class này
 */
@MappedSuperclass
@Getter
@Setter
public abstract class PrimaryEntity extends AuditEntity implements IsIdentified<UUID> {

    /**
     * Primary key - UUID tự động generate
     *
     * UuidGenerator.Style.TIME: UUID version 7 (time-based, sortable)
     * Tốt hơn UUID random vì có thể sort theo thời gian
     */
    @Id
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    @JdbcTypeCode(SqlTypes.CHAR)
    private UUID id;

    /**
     * Soft delete timestamp
     *
     * NULL: Entity active
     * NOT NULL: Entity đã bị xóa
     *
     * Query cần filter: WHERE deletedAt IS NULL
     */
    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    /**
     * Check entity đã bị xóa chưa
     */
    public boolean isDeleted() {
        return deletedAt != null;
    }

    /**
     * Soft delete entity
     */
    public void softDelete() {
        this.deletedAt = LocalDateTime.now();
    }

    /**
     * Restore entity đã xóa
     */
    public void restore() {
        this.deletedAt = null;
    }

    @Override
    public UUID getId() {
        return id;
    }
}

/**
 * Cách sử dụng:
 *
 * @Entity
 * @Table(name = "users")
 * public class User extends PrimaryEntity {
 *     // Tự động có: id, createdAt, updatedAt, deletedAt
 *
 *     private String email;
 *     private String fullName;
 *     // ... other fields
 * }
 *
 * Trong Repository, cần filter soft deleted:
 *
 * @Query("SELECT u FROM User u WHERE u.deletedAt IS NULL")
 * List<User> findAllActive();
 *
 * Hoặc dùng @Where annotation trên Entity:
 *
 * @Entity
 * @Where(clause = "deleted_at IS NULL")
 * public class User extends PrimaryEntity {
 *     // Mọi query tự động filter deletedAt IS NULL
 * }
 */