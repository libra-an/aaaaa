package com.beeknowledge.entity.base;

/**
 * IsIdentified Interface - Đảm bảo entity có getId() method
 *
 * Generic type T: Kiểu dữ liệu của ID (UUID, Long, Integer...)
 *
 * Dùng cho:
 * - Generic methods cần truy cập ID của entity
 * - Mapper classes
 * - Utility methods
 */
public interface IsIdentified<T> {

    /**
     * Lấy ID của entity
     *
     * @return ID của entity
     */
    T getId();
}

/**
 * Cách sử dụng:
 *
 * // Generic method có thể dùng cho mọi entity có ID
 * public <T extends IsIdentified<UUID>> void logEntityId(T entity) {
 *     System.out.println("Entity ID: " + entity.getId());
 * }
 *
 * // Mapper có thể dùng getId() mà không cần biết entity cụ thể
 * public class BaseMapper {
 *     public <T extends IsIdentified<UUID>> UUID extractId(T entity) {
 *         return entity.getId();
 *     }
 * }
 */