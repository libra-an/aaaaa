package com.beeknowledge.core.client.service.user;

import com.beeknowledge.core.profile.service.UploadService; // THAY ĐỔI: Import UploadService
import com.beeknowledge.entity.*;
import com.beeknowledge.exception.BadRequestException;
import com.beeknowledge.exception.ResourceNotFoundException;
// import com.beeknowledge.media.MediaService; // THAY ĐỔI: Xóa MediaService
import com.beeknowledge.model.dto.response.client.user.ProfileResponse;
import com.beeknowledge.model.dto.response.client.user.TagResponse;
import com.beeknowledge.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileService {

    private final UserRepository userRepository;
    private final CampusRepository campusRepository;
    private final CourseRepository courseRepository;
    private final SpecializationRepository specializationRepository;
    private final TagRepository tagRepository;
    private final UserTagRepository userTagRepository;
    // private final MediaService mediaService; // THAY ĐỔI: Xóa dòng này
    private final UploadService uploadService; // THAY ĐỔI: Thêm UploadService

    @Transactional
    public ProfileResponse completeStudentInfo(UUID userId, Integer campusId, Integer courseId,
                                               Integer majorId, Integer specializationId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Campus campus = campusRepository.findById(campusId)
                .orElseThrow(() -> new ResourceNotFoundException("Campus", "id", campusId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", courseId));

        Specialization specialization = specializationRepository.findById(specializationId)
                .orElseThrow(() -> new ResourceNotFoundException("Specialization", "id", specializationId));

        if (majorId != null && !specialization.getMajor().getId().equals(majorId)) {
            throw new BadRequestException("Specialization does not belong to the selected major");
        }

        user.setCampus(campus);
        user.setCourse(course);
        user.setSpecialization(specialization);

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Transactional
    public ProfileResponse completePersonalInfo(UUID userId, String phoneNumber, String bio,
                                                MultipartFile profileImage) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        if (user.getCampus() == null || user.getCourse() == null || user.getSpecialization() == null) {
            throw new BadRequestException("Please complete student information first (Step 1)");
        }

        if (phoneNumber != null && !phoneNumber.isEmpty()) {
            if (userRepository.existsByPhoneNumber(phoneNumber)) {
                User existingUser = userRepository.findByPhoneNumber(phoneNumber).orElse(null);
                if (existingUser != null && !existingUser.getId().equals(userId)) {
                    throw new BadRequestException("Phone number already exists");
                }
            }
            user.setPhoneNumber(phoneNumber);
        }

        if (bio != null && !bio.isEmpty()) {
            user.setBio(bio);
        }

        // 5. Upload avatar nếu có
        log.info(">>> profileImage: {}", profileImage);
        log.info(">>> profileImage isEmpty: {}", profileImage == null ? "null" : profileImage.isEmpty());

        if (profileImage != null && !profileImage.isEmpty()) {
            log.info(">>> Start uploading avatar...");

            // Xóa avatar cũ nếu có
            if (user.getProfileImageUrl() != null) {
                uploadService.deleteImage(user.getProfileImageUrl()); // THAY ĐỔI: Dùng uploadService
            }

            // Upload avatar mới
            try {
                String imageUrl = uploadService.uploadImage(profileImage, "avatars"); // THAY ĐỔI: Dùng uploadService
                user.setProfileImageUrl(imageUrl);
                log.info("✅ Avatar uploaded: {}", imageUrl);
            } catch (Exception e) {
                log.error("❌ Lỗi khi upload ảnh: {}", e.getMessage(), e);
                // Bạn có thể quyết định ném ra lỗi hoặc bỏ qua lỗi upload ảnh
                throw new BadRequestException("Lỗi khi upload ảnh: " + e.getMessage());
            }
        }

        user.completeProfile();
        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public ProfileResponse getProfile(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        return mapToResponse(user);
    }

    public boolean isProfileCompleted(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        return user.isProfileCompleted();
    }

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

    @Transactional
    public List<TagResponse> selectTopics(UUID userId, List<Integer> tagIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        List<Tag> tags = tagRepository.findAllById(tagIds);
        if (tags.size() != tagIds.size()) {
            throw new BadRequestException("Some tags not found");
        }

        userTagRepository.deleteByUserId(userId);

        List<UserTag> userTags = tags.stream()
                .map(tag -> {
                    UserTag userTag = new UserTag();
                    userTag.setUser(user);
                    userTag.setTag(tag);
                    return userTag;
                })
                .toList();

        userTagRepository.saveAll(userTags);

        return tags.stream()
                .map(tag -> TagResponse.builder()
                        .id(tag.getId())
                        .name(tag.getName())
                        .slug(tag.getSlug())
                        .iconUrl(tag.getIconUrl())
                        .description(tag.getDescription())
                        .build())
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TagResponse> getUserTopics(UUID userId) {
        List<UserTag> userTags = userTagRepository.findByUserId(userId);

        return userTags.stream()
                .map(ut -> TagResponse.builder()
                        .id(ut.getTag().getId())
                        .name(ut.getTag().getName())
                        .slug(ut.getTag().getSlug())
                        .iconUrl(ut.getTag().getIconUrl())
                        .description(ut.getTag().getDescription())
                        .build())
                .toList();
    }
}
