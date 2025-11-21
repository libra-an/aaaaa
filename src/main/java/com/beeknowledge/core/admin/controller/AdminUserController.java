package com.beeknowledge.core.admin.controller;

import com.beeknowledge.core.admin.service.AdminUserService;
import com.beeknowledge.model.dto.response.client.common.ApiResponse;
import com.beeknowledge.model.dto.response.client.user.ProfileResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin - User Management", description = "APIs quản lý user (Admin only)")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final AdminUserService adminUserService;

    @GetMapping
    @Operation(summary = "Lấy danh sách tất cả users")
    public ResponseEntity<ApiResponse<List<ProfileResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        log.info("Admin get all users: page={}, size={}", page, size);

        List<ProfileResponse> users = adminUserService.getAllUsers(page, size);

        return ResponseEntity.ok(
                ApiResponse.success("Get all users successfully", users));
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Lấy thông tin chi tiết user")
    public ResponseEntity<ApiResponse<ProfileResponse>> getUserById(
            @PathVariable UUID userId) {

        log.info("Admin get user by ID: {}", userId);

        ProfileResponse user = adminUserService.getUserById(userId);

        return ResponseEntity.ok(
                ApiResponse.success(user));
    }

    @PostMapping("/{userId}/ban")
    @Operation(summary = "Ban user (cấm hoạt động)")
    public ResponseEntity<ApiResponse<String>> banUser(
            @PathVariable UUID userId,
            @RequestParam(required = false) String reason,
            @RequestParam(defaultValue = "7") int days) {

        log.info("Admin ban user: {}, reason: {}, days: {}", userId, reason, days);

        adminUserService.banUser(userId, reason, days);

        return ResponseEntity.ok(
                ApiResponse.success("User banned successfully"));
    }

    /**
     * Unban user
     */
    @PostMapping("/{userId}/unban")
    @Operation(summary = "Unban user (bỏ cấm)")
    public ResponseEntity<ApiResponse<String>> unbanUser(
            @PathVariable UUID userId) {

        log.info("Admin unban user: {}", userId);

        adminUserService.unbanUser(userId);

        return ResponseEntity.ok(
                ApiResponse.success("User unbanned successfully"));
    }
    @DeleteMapping("/{userId}")
    @Operation(summary = "Xóa user (soft delete)")
    public ResponseEntity<ApiResponse<String>> deleteUser(
            @PathVariable UUID userId) {
        log.info("Admin delete user: {}", userId);
        adminUserService.deleteUser(userId);
        return ResponseEntity.ok(
                ApiResponse.success("User deleted successfully"));
    }
}