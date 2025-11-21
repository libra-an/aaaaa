package com.beeknowledge.model.dto.response.client.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * API Response - Wrapper cho mọi success response
 *
 * Format chuẩn:
 * {
 *   "success": true,
 *   "message": "Operation successful",
 *   "data": {...},
 *   "timestamp": "2025-10-19T10:30:00"
 * }
 *
 * Generic type T: Kiểu dữ liệu của data
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)  // Không serialize field null
public class ApiResponse<T> {

    /**
     * Trạng thái success (luôn true cho ApiResponse)
     */
    @Builder.Default
    private Boolean success = true;

    /**
     * Message mô tả kết quả
     * Ví dụ: "User created successfully", "Post updated"
     */
    private String message;

    /**
     * Data trả về
     * Có thể là object, list, hoặc null
     */
    private T data;

    /**
     * Timestamp của response
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    /**
     * Factory methods - Tạo response nhanh
     */

    // Trả về data không có message
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .data(data)
                .build();
    }

    // Trả về data + message
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    // Trả về chỉ message, không có data
    public static <T> ApiResponse<T> success(String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .build();
    }
}

/**
 * Cách sử dụng trong Controller:
 *
 * @PostMapping("/posts")
 * public ResponseEntity<ApiResponse<PostResponse>> createPost(@RequestBody CreatePostRequest request) {
 *     PostResponse post = postService.createPost(request);
 *     return ResponseEntity.ok(ApiResponse.success("Post created successfully", post));
 * }
 *
 * @GetMapping("/posts/{id}")
 * public ResponseEntity<ApiResponse<PostResponse>> getPost(@PathVariable UUID id) {
 *     PostResponse post = postService.getPost(id);
 *     return ResponseEntity.ok(ApiResponse.success(post));
 * }
 *
 * @DeleteMapping("/posts/{id}")
 * public ResponseEntity<ApiResponse<Void>> deletePost(@PathVariable UUID id) {
 *     postService.deletePost(id);
 *     return ResponseEntity.ok(ApiResponse.success("Post deleted successfully"));
 * }
 */