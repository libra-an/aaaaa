package com.beeknowledge.model.dto.response.auth;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Auth Response DTO
 * <p>
 * Trả về sau khi đăng ký/đăng nhập thành công
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthResponse {

    private String accessToken;

    private String refreshToken;

    /**
     * Token type (mặc định "Bearer")
     */
    @Builder.Default
    private String tokenType = "Bearer";

    private UUID userId;

    private String email;

    private String fullName;

    private String role;

    /**
     * Profile đã hoàn thành chưa
     * Dùng để redirect sang CompleteProfile nếu chưa
     */
    private Boolean profileCompleted;
}