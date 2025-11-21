package com.beeknowledge.exception;

/**
 * Forbidden Exception - Không đủ quyền thực hiện action
 *
 * HTTP Status: 403 FORBIDDEN
 *
 * Dùng khi:
 * - Token hợp lệ nhưng không đủ quyền (user role vs admin role)
 * - Không phải owner của resource (không thể edit post của người khác)
 * - Account bị ban
 */
public class ForbiddenException extends RuntimeException {

    public ForbiddenException(String message) {
        super(message);
    }
}

/**
 * Cách sử dụng:
 *
 * // Không phải owner
 * if (!post.getUser().getId().equals(currentUserId)) {
 *     throw new ForbiddenException("You can only edit your own posts");
 * }
 *
 * // Không đủ quyền admin
 * if (!currentUser.getRole().equals("ADMIN")) {
 *     throw new ForbiddenException("Admin access required");
 * }
 *
 * // Account bị ban
 * if (user.isBanned()) {
 *     throw new ForbiddenException("Your account has been banned");
 * }
 *
 * // Action không cho phép
 * if (comment.getPost().getStatus().equals("DELETED")) {
 *     throw new ForbiddenException("Cannot comment on deleted post");
 * }
 *
 * Phân biệt 401 vs 403:
 * - 401 UNAUTHORIZED: "Bạn là ai?" (chưa đăng nhập, token sai)
 * - 403 FORBIDDEN: "Tôi biết bạn là ai, nhưng bạn không được phép" (đã đăng nhập nhưng thiếu quyền)
 */