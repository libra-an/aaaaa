package com.beeknowledge.core.admin.service;

import com.beeknowledge.exception.ResourceNotFoundException;
import com.beeknowledge.model.dto.response.client.user.ProfileResponse;
import com.beeknowledge.entity.User;
import com.beeknowledge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminUserService {

    private final UserRepository userRepository;

    /**
     * Lấy danh sách tất cả users (có phân trang)
     */
    @Transactional(readOnly = true)
    public List<ProfileResponse> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        List<User> users = userRepository.findAll(pageable).getContent();

        return users.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Lấy thông tin chi tiết 1 user
     */
    @Transactional(readOnly = true)
    public ProfileResponse getUserById(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        return mapToResponse(user);
    }

    /**
     * Ban user
     */
    @Transactional
    public void banUser(UUID userId, String reason, int days) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        LocalDateTime bannedUntil = LocalDateTime.now().plusDays(days);

        user.setIsBanned(true);
        user.setBannedUntil(bannedUntil);

        userRepository.save(user);

        log.info("User {} banned until {}, reason: {}", userId, bannedUntil, reason);
    }

    /**
     * Unban user
     */
    @Transactional
    public void unbanUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        user.setIsBanned(false);
        user.setBannedUntil(null);

        userRepository.save(user);

        log.info("User {} unbanned", userId);
    }

    /**
     * Xóa user (soft delete)
     */
    @Transactional
    public void deleteUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        user.setDeletedAt(LocalDateTime.now());

        userRepository.save(user);

        log.info("User {} soft deleted", userId);
    }

    /**
     * Map User entity -> ProfileResponse DTO
     */
    private ProfileResponse mapToResponse(User user) {
        ProfileResponse.ProfileResponseBuilder builder = ProfileResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .mssv(user.getMssv())
                .phoneNumber(user.getPhoneNumber())
                .bio(user.getBio())
                .profileImageUrl(user.getProfileImageUrl())
                .role(user.getRole().name())
                .totalPoints(user.getTotalPoints())
                .profileCompleted(user.isProfileCompleted())
                .createdAt(user.getCreatedAt())
                .profileCompletedAt(user.getProfileCompletedAt());

        if (user.getCampus() != null) {
            builder.campus(ProfileResponse.CampusInfo.builder()
                    .id(user.getCampus().getId())
                    .name(user.getCampus().getName())
                    .address(user.getCampus().getAddress())
                    .build());
        }
        if (user.getCourse() != null) {
            builder.course(ProfileResponse.CourseInfo.builder()
                    .id(user.getCourse().getId())
                    .name(user.getCourse().getName())
                    .startYear(user.getCourse().getStartYear())
                    .build());
        }

        if (user.getSpecialization() != null) {
            builder.specialization(ProfileResponse.SpecializationInfo.builder()
                    .id(user.getSpecialization().getId())
                    .name(user.getSpecialization().getName())
                    .slug(user.getSpecialization().getSlug())
                    .build());
        }

        return builder.build();
    }
}