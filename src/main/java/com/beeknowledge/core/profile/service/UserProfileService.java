package com.beeknowledge.core.profile.service;

import com.beeknowledge.core.auth.security.JwtTokenProvider;
import com.beeknowledge.entity.Follower;
import com.beeknowledge.entity.Post;
import com.beeknowledge.model.dto.request.client.user.UserProfileUpdateRequestDTO;
import com.beeknowledge.model.dto.response.client.user.PostFeedDTO;
import com.beeknowledge.model.dto.response.client.user.UserFollowerDTO;
import com.beeknowledge.model.dto.response.client.user.UserFrofileResponse;
import com.beeknowledge.entity.User;
import com.beeknowledge.repository.*;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserProfileService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FollowerRepository followerRepository;
    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    @Autowired
    private LikeRepository likeRepository;
    @Autowired
    private ShareRepository shareRepository;

    @Autowired
    private PostService postService;

    @Autowired
    private PostRepository postRepository;
    private Long calculateContributionScore(UUID userId) {
        long postCount = postRepository.countByUserId(userId);
        User user = userRepository.findById(userId).orElse(null);
        long totalPoints = (user != null && user.getTotalPoints() != null) ? user.getTotalPoints() : 0;
        long likesReceived = likeRepository.countByPost_UserId(userId);
        long contributionScore = (postCount * 5) + (totalPoints * 1) + (likesReceived * 2);
        return contributionScore;
    }
    public UserFrofileResponse TrangCaNhan(String token) {
        UUID userId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
        Long followers = followerRepository.countFollowersByUserId(userId);
        Long following = followerRepository.countFollowingByUserId(userId);
        Long contributionScore = calculateContributionScore(userId);
        long postCount = postService.countPostsByUserId(userId);
        UserFrofileResponse response = new UserFrofileResponse(user, followers, following);
        response.setContributionScore(contributionScore);
        response.setPostCount(postCount);
        return response;
    }

    @Transactional()
    public List<UserFollowerDTO> getDanhSachNguoiTheoDoi(String token) {
        UUID userId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));
        System.out.println("ID LẤY TỪ TOKEN: " + userId);
        List<User> followers = followerRepository.findFollowersByUserId(userId);

        return followers.stream()
                .map(UserFollowerDTO::new)
                .collect(Collectors.toList());
    }
    @Transactional()
    public List<UserFollowerDTO> getDanhSachDangTheoDoi(String token) {
        UUID userId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));

        List<User> following = followerRepository.findFollowingByUserId(userId);

        return following.stream()
                .map(UserFollowerDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public void followUser(String token, UUID userToFollowId) {
        try {
            UUID currentUserId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));

            if (currentUserId.equals(userToFollowId)) {
                throw new IllegalArgumentException("Bạn không thể tự theo dõi chính mình.");
            }

            // Kiểm tra đã follow chưa trước khi query User
            if (followerRepository.existsByFollowerIdAndFollowingId(currentUserId, userToFollowId)) {
                throw new IllegalStateException("Bạn đã theo dõi người dùng này rồi.");
            }

            User follower = userRepository.findById(currentUserId)
                    .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy người dùng hiện tại"));

            User following = userRepository.findById(userToFollowId)
                    .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy người dùng để theo dõi"));

            Follower newFollow = new Follower();
            newFollow.setId(new Follower.FollowerId());
            newFollow.setFollower(follower);
            newFollow.setFollowing(following);
            followerRepository.save(newFollow);
            followerRepository.flush();

        } catch (IllegalArgumentException | IllegalStateException | EntityNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi theo dõi người dùng: " + e.getMessage(), e);
        }
    }

    @Transactional
    public void unfollowUser(String token, UUID userToUnfollowId) {
        try {
            UUID currentUserId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));

            if (currentUserId.equals(userToUnfollowId)) {
                throw new IllegalArgumentException("Bạn không thể bỏ theo dõi chính mình.");
            }

            long deletedCount = followerRepository.deleteByFollowerIdAndFollowingId(currentUserId, userToUnfollowId);

            if (deletedCount == 0) {
                throw new EntityNotFoundException("Bạn chưa theo dõi người dùng này.");
            }

        } catch (IllegalArgumentException | EntityNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi bỏ theo dõi người dùng: " + e.getMessage(), e);
        }
    }
    @Transactional()
    public UserFrofileResponse getTrangCaNhanKhac(UUID profileUserId, String token) {
        UUID currentUserId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));
        User user = userRepository.findById(profileUserId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
        Long followers = followerRepository.countFollowersByUserId(profileUserId);
        Long following = followerRepository.countFollowingByUserId(profileUserId);
        Long contributionScore = calculateContributionScore(profileUserId);
        long postCount = postService.countPostsByUserId(profileUserId);

        UserFrofileResponse response = new UserFrofileResponse(user, followers, following);
        boolean isFollowing = followerRepository.existsByFollowerIdAndFollowingId(currentUserId, profileUserId);
        response.setIsFollowing(isFollowing);
        response.setContributionScore(contributionScore);
        response.setPostCount(postCount);
        return response;
    }

    @Transactional
    public UserFrofileResponse updateTrangCaNhan(String token, UserProfileUpdateRequestDTO request) {
        UUID currentUserId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));
        User user = userRepository.findById(currentUserId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
        if (request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }
        if (request.getBio() != null) {
            user.setBio(request.getBio());
        }
        if (request.getProfileImageUrl() != null) {
            user.setProfileImageUrl(request.getProfileImageUrl());
        }
        if (request.getPhoneNumber() != null) {
            user.setPhoneNumber(request.getPhoneNumber());
        }
        User updatedUser = userRepository.save(user);
        Long followers = followerRepository.countFollowersByUserId(currentUserId);
        Long following = followerRepository.countFollowingByUserId(currentUserId);
        return new UserFrofileResponse(updatedUser, followers, following);
    }
    @Transactional
    public List<UserFollowerDTO> getFollowersByUserId(UUID profileUserId) {
        List<User> followers = followerRepository.findFollowersByUserId(profileUserId);
        return followers.stream()
                .map(UserFollowerDTO::new)
                .collect(Collectors.toList());
    }
    @Transactional
    public List<UserFollowerDTO> getFollowingByUserId(UUID profileUserId) {
        List<User> following = followerRepository.findFollowingByUserId(profileUserId);
        return following.stream()
                .map(UserFollowerDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<PostFeedDTO> getDanhSachBaiVietDaThich(String token) {
        UUID currentUserId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));
        List<Post> likedPosts = likeRepository.findLikedPostsByUserId(currentUserId);
        return likedPosts.stream()
                .map(PostFeedDTO::new) // <-- THAY THẾ TÊN DTO NÀY
                .collect(Collectors.toList());
    }

    @Transactional
    public List<PostFeedDTO> getDanhSachBaiVietDaChiaSe(String token) {
        UUID currentUserId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));
        List<Post> sharedPosts = shareRepository.findSharedPostsByUserId(currentUserId);
        return sharedPosts.stream()
                .map(PostFeedDTO::new)
                .collect(Collectors.toList());
    }
    @Transactional
    public List<PostFeedDTO> getSharedPostsByUserId(UUID profileUserId) {
        List<Post> sharedPosts = shareRepository.findSharedPostsByUserId(profileUserId);
        return sharedPosts.stream()
                .map(PostFeedDTO::new)
                .collect(Collectors.toList());
    }
}
