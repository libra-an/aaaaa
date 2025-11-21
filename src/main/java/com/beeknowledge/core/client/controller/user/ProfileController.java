package com.beeknowledge.core.client.controller.user;

import com.beeknowledge.model.dto.response.client.user.ProfileResponse;
import com.beeknowledge.model.dto.response.client.common.ApiResponse;
import com.beeknowledge.model.dto.response.client.user.TagResponse;
import com.beeknowledge.entity.User;
import com.beeknowledge.core.auth.security.CustomUserDetails;
import com.beeknowledge.core.client.service.user.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

import com.beeknowledge.model.dto.request.client.user.SelectTopicsRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Profile", description = "APIs hoàn thành hồ sơ")
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping("/student-info")
    @Operation(summary = "Hoàn thành thông tin sinh viên (Bước 1)")
    public ResponseEntity<ApiResponse<ProfileResponse>> completeStudentInfo(
            @RequestBody StudentInfoRequest request,
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User currentUser = userDetails.getUserEntity();

        log.info("Complete student info for user: {} ({})", currentUser.getId(), currentUser.getEmail());

        ProfileResponse response = profileService.completeStudentInfo(
                currentUser.getId(),
                request.campusId(),
                request.courseId(),
                request.majorId(),
                request.specializationId()
        );

        return ResponseEntity.ok(ApiResponse.success("Student info completed", response));
    }

    @PostMapping(value = "/personal-info")
    @Operation(summary = "Hoàn thành thông tin cá nhân (Bước 2)")
    public ResponseEntity<ApiResponse<ProfileResponse>> completePersonalInfo(
            @RequestPart(value = "phoneNumber", required = false) String phoneNumber,
            @RequestPart(value = "bio", required = false) String bio,
            @RequestPart(value = "profileImage", required = false) MultipartFile profileImage,
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User currentUser = userDetails.getUserEntity();

        log.info("Complete personal info for user: {} ({})", currentUser.getId(), currentUser.getEmail());

        ProfileResponse response = profileService.completePersonalInfo(
                currentUser.getId(),
                phoneNumber,
                bio,
                profileImage
        );

        return ResponseEntity.ok(ApiResponse.success("Profile completed successfully", response));
    }

    @GetMapping("/me")
    @Operation(summary = "Lấy thông tin profile của bản thân")
    public ResponseEntity<ApiResponse<ProfileResponse>> getMyProfile(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User currentUser = userDetails.getUserEntity();
        ProfileResponse response = profileService.getProfile(currentUser.getId());
        return ResponseEntity.ok(ApiResponse.success(response));
    }



    @GetMapping("/{userId}")
    @Operation(summary = "Lấy thông tin profile người dùng")
    public ResponseEntity<ApiResponse<ProfileResponse>> getProfile(@PathVariable UUID userId) {
        ProfileResponse response = profileService.getProfile(userId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    public record StudentInfoRequest(
            Integer campusId,
            Integer courseId,
            Integer majorId,
            Integer specializationId
    ) {
    }

    @PostMapping("/topics")
    @Operation(summary = "Chọn topics quan tâm")
    public ResponseEntity<ApiResponse<List<TagResponse>>> selectTopics(
            @RequestBody @Valid SelectTopicsRequest request,
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User currentUser = userDetails.getUserEntity();

        log.info("Select topics for user: {} ({})", currentUser.getId(), currentUser.getEmail());

        List<TagResponse> tags = profileService.selectTopics(currentUser.getId(), request.getTagIds());
        return ResponseEntity.ok(ApiResponse.success("Topics selected successfully", tags));
    }

    @GetMapping("/topics")
    @Operation(summary = "Lấy danh sách topics đã chọn")
    public ResponseEntity<ApiResponse<List<TagResponse>>> getTopics(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User currentUser = userDetails.getUserEntity();

        List<TagResponse> tags = profileService.getUserTopics(currentUser.getId());
        return ResponseEntity.ok(ApiResponse.success(tags));
    }
}
