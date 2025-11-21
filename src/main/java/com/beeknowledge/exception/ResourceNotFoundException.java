package com.beeknowledge.exception;

/**
 * Resource Not Found Exception - Không tìm thấy resource
 *
 * HTTP Status: 404 NOT FOUND
 *
 * Dùng khi:
 * - Không tìm thấy user/post/comment theo ID
 * - Endpoint không tồn tại
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resource, String field, Object value) {
        super(String.format("%s not found with %s: %s", resource, field, value));
    }
}

/**
 * Cách sử dụng:
 *
 * // Cách 1: Message tự do
 * throw new ResourceNotFoundException("User not found");
 *
 * // Cách 2: Format chuẩn
 * throw new ResourceNotFoundException("User", "id", userId);
 * // Output: "User not found with id: 550e8400-e29b-41d4-a716-446655440000"
 *
 * throw new ResourceNotFoundException("Post", "slug", "spring-boot-tutorial");
 * // Output: "Post not found with slug: spring-boot-tutorial"
 *
 * Ví dụ trong Service:
 *
 * public PostResponse getPost(UUID id) {
 *     Post post = postRepository.findById(id)
 *         .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
 *
 *     return postMapper.toResponse(post);
 * }
 */