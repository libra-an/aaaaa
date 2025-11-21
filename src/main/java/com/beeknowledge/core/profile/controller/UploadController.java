package com.beeknowledge.core.profile.controller;

import com.beeknowledge.core.profile.service.UploadService;
import com.beeknowledge.model.dto.response.client.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/upload")
@RequiredArgsConstructor
@Slf4j
public class UploadController {

    private final UploadService uploadService;

    @PostMapping("/avatar")
    public ResponseEntity<ApiResponse<Map<String, String>>> uploadAvatar(
            @RequestParam("image") MultipartFile file,
            Authentication authentication
    ) {
        try {
            log.info("📤 Upload avatar request from user: {}", authentication.getName());
            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.<Map<String, String>>builder()
                                .message("File không được để trống")
                                .build());
            }
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.<Map<String, String>>builder()
                                .message("File phải là ảnh (JPEG, PNG, GIF)")
                                .build());
            }
            if (file.getSize() > 5 * 1024 * 1024) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.<Map<String, String>>builder()
                                .message("Kích thước ảnh không được vượt quá 5MB")
                                .build());
            }
            String imageUrl = uploadService.uploadImage(file, "avatars");
            Map<String, String> data = new HashMap<>();
            data.put("imageUrl", imageUrl);
            log.info("✅ Upload avatar thành công: {}", imageUrl);
            return ResponseEntity.ok(ApiResponse.<Map<String, String>>builder()
                    .message("Upload ảnh thành công")
                    .data(data)
                    .build());

        } catch (Exception e) {
            log.error("❌ Lỗi upload avatar: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Map<String, String>>builder()
                            .message("Lỗi khi upload ảnh: " + e.getMessage())
                            .build());
        }
    }
    @PostMapping("/post")
    public ResponseEntity<ApiResponse<Map<String, String>>> uploadPostMedia(
            @RequestParam("image") MultipartFile file,
            Authentication authentication
    ) {
        try {
            log.info("📤 Upload post media from user: {}", authentication.getName());

            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.<Map<String, String>>builder()
                                .message("File không được để trống")
                                .build());
            }

            // Validate file type (image or video)
            String contentType = file.getContentType();
            if (contentType == null ||
                    (!contentType.startsWith("image/") && !contentType.startsWith("video/"))) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.<Map<String, String>>builder()
                                .message("File phải là ảnh hoặc video")
                                .build());
            }

            // Validate file size (10MB)
            if (file.getSize() > 10 * 1024 * 1024) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.<Map<String, String>>builder()
                                .message("Kích thước file không được vượt quá 10MB")
                                .build());
            }

            String imageUrl = uploadService.uploadImage(file, "posts");

            Map<String, String> data = new HashMap<>();
            data.put("imageUrl", imageUrl);

            log.info("✅ Upload post media thành công: {}", imageUrl);

            return ResponseEntity.ok(ApiResponse.<Map<String, String>>builder()
                    .message("Upload file thành công")
                    .data(data)
                    .build());

        } catch (Exception e) {
            log.error("❌ Lỗi upload post media: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Map<String, String>>builder()
                            .message("Lỗi khi upload file: " + e.getMessage())
                            .build());
        }
    }
}