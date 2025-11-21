package com.beeknowledge.exception;

/**
 * Bad Request Exception - Request không hợp lệ
 *
 * HTTP Status: 400 BAD REQUEST
 *
 * Dùng khi:
 * - Dữ liệu đầu vào không hợp lệ (ngoài validation chuẩn)
 * - Business logic không cho phép action
 * - Duplicate resource (email đã tồn tại)
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}

/**
 * Cách sử dụng:
 *
 * // Validation logic không hợp lệ
 * if (postId == null && commentId == null) {
 *     throw new BadRequestException("Must like either a post or a comment");
 * }
 *
 * // Duplicate resource
 * if (userRepository.existsByEmail(email)) {
 *     throw new BadRequestException("Email already exists");
 * }
 *
 * // Business logic
 * if (post.getUser().getId().equals(currentUserId)) {
 *     throw new BadRequestException("Cannot follow yourself");
 * }
 *
 * // Invalid state
 * if (user.isBanned()) {
 *     throw new BadRequestException("User is banned");
 * }
 */