package com.beeknowledge.model.dto.response.client.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Error Response - Wrapper cho mọi error response
 *
 * Format chuẩn:
 * {
 *   "success": false,
 *   "message": "Validation failed",
 *   "error": "BAD_REQUEST",
 *   "status": 400,
 *   "details": ["Email is required", "Password is too short"],
 *   "timestamp": "2025-10-19T10:30:00"
 * }
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    /**
     * Trạng thái success (luôn false cho ErrorResponse)
     */
    @Builder.Default
    private Boolean success = false;

    /**
     * Message mô tả lỗi
     * Ví dụ: "User not found", "Invalid credentials"
     */
    private String message;

    /**
     * Error code/type
     * Ví dụ: "NOT_FOUND", "BAD_REQUEST", "UNAUTHORIZED"
     */
    private String error;

    /**
     * HTTP status code
     * Ví dụ: 400, 401, 403, 404, 500
     */
    private Integer status;

    /**
     * Chi tiết lỗi (dùng cho validation errors)
     * Ví dụ: ["Email is required", "Password must be at least 8 characters"]
     */
    private List<String> details;

    /**
     * Timestamp của error
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}

/**
 * Cách sử dụng trong GlobalExceptionHandler:
 *
 * @ExceptionHandler(ResourceNotFoundException.class)
 * public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
 *     ErrorResponse error = ErrorResponse.builder()
 *         .message(ex.getMessage())
 *         .error("NOT_FOUND")
 *         .status(404)
 *         .build();
 *
 *     return ResponseEntity.status(404).body(error);
 * }
 *
 * @ExceptionHandler(MethodArgumentNotValidException.class)
 * public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
 *     List<String> errors = ex.getBindingResult()
 *         .getFieldErrors()
 *         .stream()
 *         .map(FieldError::getDefaultMessage)
 *         .toList();
 *
 *     ErrorResponse error = ErrorResponse.builder()
 *         .message("Validation failed")
 *         .error("VALIDATION_ERROR")
 *         .status(400)
 *         .details(errors)
 *         .build();
 *
 *     return ResponseEntity.badRequest().body(error);
 * }
 */