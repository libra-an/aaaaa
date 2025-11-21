package com.beeknowledge.exception;

/**
 * Unauthorized Exception - Không có quyền truy cập
 *
 * HTTP Status: 401 UNAUTHORIZED
 *
 * Dùng khi:
 * - Không có token hoặc token không hợp lệ
 * - Token hết hạn
 * - Sai username/password khi login
 */
public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException(String message) {
        super(message);
    }
}

/**
 * Cách sử dụng:
 *
 * // Token không hợp lệ
 * if (!jwtService.validateToken(token)) {
 *     throw new UnauthorizedException("Invalid token");
 * }
 *
 * // Token hết hạn
 * if (jwtService.isTokenExpired(token)) {
 *     throw new UnauthorizedException("Token expired");
 * }
 *
 * // Sai password
 * if (!passwordEncoder.matches(password, user.getPasswordHash())) {
 *     throw new UnauthorizedException("Invalid credentials");
 * }
 *
 * // Không có token
 * if (token == null || token.isEmpty()) {
 *     throw new UnauthorizedException("Access token is required");
 * }
 */