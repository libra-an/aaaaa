package com.beeknowledge.core.auth.controller;

import com.beeknowledge.model.dto.request.auth.LoginRequest;
import com.beeknowledge.model.dto.request.auth.SignUpRequest;
import com.beeknowledge.model.dto.response.auth.AuthResponse;
import com.beeknowledge.model.dto.response.client.common.ApiResponse;
import com.beeknowledge.core.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "API cho đăng ký, đăng nhập, refresh token, logout")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/signup")
    @Operation(summary = "BƯỚC 1: Bắt đầu đăng ký (Gửi OTP)")
    public ResponseEntity<ApiResponse<String>> signUp(
            @RequestBody @Valid SignUpRequest request) {
        String message = authService.initiateRegistration(request);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(message, null));
    }
    @PostMapping("/verify-registration")
    @Operation(summary = "BƯỚC 2: Xác thực OTP và hoàn tất đăng ký")
    public ResponseEntity<ApiResponse<AuthResponse>> verifyRegistration(
            @RequestBody @Valid VerifyRegistrationRequest verifyRequest,
            HttpServletRequest httpRequest) {

        // Gọi service để xác thực OTP và tạo user
        AuthResponse response = authService.completeRegistration(
                verifyRequest.email(),
                verifyRequest.otp(),
                httpRequest
        );
        // Trả về thông tin đăng nhập (HTTP 201 CREATED)
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Đăng ký tài khoản thành công", response));
    }
    @PostMapping("/login")
    @Operation(summary = "Đăng nhập")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @RequestBody @Valid LoginRequest request,
            HttpServletRequest httpRequest) {
        AuthResponse response = authService.login(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }
    @PostMapping("/refresh")
    @Operation(summary = "Làm mới access token")
    public ResponseEntity<ApiResponse<AuthResponse>> refreshToken(
            @RequestBody RefreshTokenRequest request) {
        AuthResponse response = authService.refreshToken(request.refreshToken());
        return ResponseEntity.ok(ApiResponse.success("Token refreshed", response));
    }
    @PostMapping("/logout")
    @Operation(summary = "Đăng xuất")
    public ResponseEntity<ApiResponse<Void>> logout(@RequestBody LogoutRequest request) {
        authService.logout(request.userId());
        return ResponseEntity.ok(ApiResponse.success("Logout successful"));
    }

    @PostMapping("/forgot-password")
    @Operation(summary = "BƯỚC 1: Yêu cầu reset mật khẩu (Gửi OTP)")
    public ResponseEntity<ApiResponse<String>> forgotPassword(
            @RequestBody @Valid PasswordResetRequest request) {

        String message = authService.initiatePasswordReset(request.email());
        return ResponseEntity.ok(ApiResponse.success(message, null));
    }

    @PostMapping("/reset-password")
    @Operation(summary = "BƯỚC 2: Hoàn tất reset mật khẩu (Xác thực OTP, đổi MK)")
    public ResponseEntity<ApiResponse<String>> resetPassword(
            @RequestBody @Valid PasswordResetCompleteRequest request) {

        String message = authService.completePasswordReset(
                request.email(),
                request.otp(),
                request.newPassword()
        );
        return ResponseEntity.ok(ApiResponse.success(message, null));
    }
    public record VerifyRegistrationRequest(
            @Valid @Email(message = "Email không hợp lệ") String email,
            @Valid @NotBlank(message = "OTP là bắt buộc")
            @Size(min = 6, max = 6, message = "OTP phải có 6 chữ số") String otp
    ) {}

    public record RefreshTokenRequest(String refreshToken) {}
    public record LogoutRequest(String userId) {}
    public record PasswordResetRequest(
            @Valid @Email(message = "Email không hợp lệ")
            @NotBlank(message = "Email là bắt buộc") String email
    ) {}
    public record PasswordResetCompleteRequest(
            @Valid @Email(message = "Email không hợp lệ")
            @NotBlank(message = "Email là bắt buộc") String email,

            @Valid @NotBlank(message = "OTP là bắt buộc")
            @Size(min = 6, max = 6, message = "OTP phải có 6 chữ số") String otp,
            @Valid @NotBlank(message = "Mật khẩu mới là bắt buộc")
            @Size(min = 8, message = "Mật khẩu mới phải có ít nhất 8 ký tự") String newPassword
    ) {}
}
