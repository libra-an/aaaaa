//package com.beeknowledge.core.profile.service;//    package com.tekseries.server.core.user.profile.service;
////
////    import com.tekseries.server.core.user.login.model.response.UserResponse;
////    import com.tekseries.server.core.user.post.model.response.PostResponse;
////    import com.tekseries.server.infrastructure.constant.EntityStatus;
////    import com.tekseries.server.infrastructure.exception.ApiException;
////    import com.tekseries.server.repository.FollowRepository;
////    import com.tekseries.server.repository.PostRepository;
////    import com.tekseries.server.repository.UserRepository;
////    import com.tekseries.server.utils.PageableObject;
////    import com.tekseries.server.utils.ResponseObject;
////    import lombok.RequiredArgsConstructor;
////    import org.springframework.beans.factory.annotation.Autowired;
////    import org.springframework.data.domain.Page;
////    import org.springframework.data.domain.PageRequest;
////    import org.springframework.data.domain.Pageable;
////    import org.springframework.data.domain.Sort;
////    import org.springframework.stereotype.Service;
////
////    import java.util.*;
////
////    @Service
////    @RequiredArgsConstructor
////    public class UserProfileService {
////    @Autowired
////        private  UserRepository userRepository;
////    @Autowired
////        private  FollowRepository followerRepository;
////    @Autowired
////        private  PostRepository postRepository;
////
////        /**
////         * Lấy thông tin hồ sơ công khai của user
////         */
////        public Map<String, Object> getPublicProfile(String username, String currentUserId) {
////            User user = userRepository.findByUsername(username)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
////
////            Map<String, Object> profile = new HashMap<>();
////            profile.put("id", user.getId());
////            profile.put("username", user.getUsername());
////            profile.put("fullName", user.getFullName());
////            profile.put("bio", user.getBio());
////            profile.put("major", user.getMajor());
////            profile.put("profileImageURL", user.getProfileImageURL());
////            profile.put("coverImageURL", user.getCoverImageURL());
////            profile.put("points", user.getPoints());
////            profile.put("level", user.getLevel());
////            profile.put("followersCount", user.getFollowersCount());
////            profile.put("followingCount", user.getFollowingCount());
////
////            // Thêm thông tin follow relationship với current user
////            if (currentUserId != null && !currentUserId.equals(user.getId())) {
////                User currentUser = userRepository.findById(currentUserId).orElse(null);
////                if (currentUser != null) {
////                    // Current user có theo dõi user này không
////                    boolean isFollowing = followerRepository.existsByUserIDAndFollowingUserIDAndStatus(
////                            currentUser, user, EntityStatus.ACTIVE
////                    );
////                    // User này có theo dõi current user không
////                    boolean isFollowedBy = followerRepository.existsByUserIDAndFollowingUserIDAndStatus(
////                            user, currentUser, EntityStatus.ACTIVE
////                    );
////                    profile.put("isFollowing", isFollowing);
////                    profile.put("isFollowedBy", isFollowedBy);
////                    profile.put("isMutualFollow", isFollowing && isFollowedBy);
////                }
////            }
////
////            return profile;
////        }
////
////        /**
////         * Lấy danh sách bài viết của user
////         */
//////        public Page<Post> getUserPosts(String username, int page, int size) {
//////            User user = userRepository.findByUsername(username)
//////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
//////
//////            Pageable pageable = PageRequest.of(page, size, Sort.by("createdDate").descending());
//////            return postRepository.findByUserIDAndStatus(user, EntityStatus.ACTIVE, pageable);
//////        }
////
////        /**
////         * Theo dõi người dùng
////         */
////        public Map<String, Object> followUserById(String currentUserId, String targetUserId) {
////            if (currentUserId.equals(targetUserId)) {
////                throw new ApiException("Không thể tự theo dõi chính mình", "SELF_FOLLOW_NOT_ALLOWED");
////            }
////
////            User currentUser = userRepository.findById(currentUserId)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng hiện tại", "USER_NOT_FOUND"));
////            User targetUser = userRepository.findById(targetUserId)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng mục tiêu", "TARGET_USER_NOT_FOUND"));
////
////            followerRepository.findByUserIDAndFollowingUserID(currentUser, targetUser)
////                    .ifPresentOrElse(
////                            follow -> {
////                                if (follow.getStatus() == EntityStatus.ACTIVE) {
////                                    throw new ApiException("Bạn đã theo dõi người này", "ALREADY_FOLLOWING");
////                                }
////                                follow.setStatus(EntityStatus.ACTIVE);
////                                followerRepository.save(follow);
////                            },
////                            () -> {
////                                var newFollow = new Follower();
////                                newFollow.setUserID(currentUser);
////                                newFollow.setFollowingUserID(targetUser);
////                                newFollow.setStatus(EntityStatus.ACTIVE);
////                                followerRepository.save(newFollow);
////                            }
////                    );
////
////            Map<String, Object> response = new HashMap<>();
////            response.put("followerId", currentUser.getId());
////            response.put("followingId", targetUser.getId());
////            response.put("status", "FOLLOWED");
////            return response;
////        }
////
////        public Map<String, Object> unfollowUserById(String currentUserId, String targetUserId) {
////            User currentUser = userRepository.findById(currentUserId)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng hiện tại", "USER_NOT_FOUND"));
////            User targetUser = userRepository.findById(targetUserId)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng mục tiêu", "TARGET_USER_NOT_FOUND"));
////
////            var follow = followerRepository.findByUserIDAndFollowingUserID(currentUser, targetUser)
////                    .orElseThrow(() -> new ApiException("Bạn chưa theo dõi người này", "NOT_FOLLOWING"));
////
////            follow.setStatus(EntityStatus.INACTIVE);
////            followerRepository.save(follow);
////
////            Map<String, Object> response = new HashMap<>();
////            response.put("followerId", currentUser.getId());
////            response.put("followingId", targetUser.getId());
////            response.put("status", "UNFOLLOWED");
////            return response;
////        }
////
////
////        /**
////         * Lấy danh sách followers
////         */
////        public Page<Map<String, Object>> getFollowersList(String currentUserId, int page, int size) {
////            User currentUser = userRepository.findById(currentUserId)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
////
////            Pageable pageable = PageRequest.of(page, size);
////            Page<User> followers = followerRepository.findFollowers(currentUser, EntityStatus.ACTIVE, pageable);
////
////            return followers.map(follower -> {
////                Map<String, Object> userInfo = new HashMap<>();
////                userInfo.put("id", follower.getId());
////                userInfo.put("username", follower.getUsername());
////                userInfo.put("fullName", follower.getFullName());
////                userInfo.put("profileImageURL", follower.getProfileImageURL());
////
////                boolean isFollowingBack = followerRepository.existsByUserIDAndFollowingUserIDAndStatus(
////                        currentUser, follower, EntityStatus.ACTIVE
////                );
////                userInfo.put("isFollowingBack", isFollowingBack);
////                return userInfo;
////            });
////        }
////
////        public Page<Map<String, Object>> getFollowingList(String currentUserId, int page, int size) {
////            // 🔹 Lấy user hiện tại từ DB
////            User currentUser = userRepository.findById(currentUserId)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
////
////            Pageable pageable = PageRequest.of(page, size);
////
////            // 🔹 Lấy danh sách những người mà currentUser đang theo dõi
////            Page<User> following = followerRepository.findFollowing(currentUser, EntityStatus.ACTIVE, pageable);
////
////            // 🔹 Map dữ liệu sang Map<String, Object> (để trả JSON đẹp)
////            return following.map(followedUser -> {
////                Map<String, Object> userInfo = new HashMap<>();
////                userInfo.put("id", followedUser.getId());
////                userInfo.put("username", followedUser.getUsername());
////                userInfo.put("fullName", followedUser.getFullName());
////                userInfo.put("profileImageURL", followedUser.getProfileImageURL());
////
////                // 🔹 Kiểm tra người được follow này có follow lại currentUser không
////                boolean isFollowedBack = followerRepository.existsByUserIDAndFollowingUserIDAndStatus(
////                        followedUser, currentUser, EntityStatus.ACTIVE
////                );
////                userInfo.put("isFollowedBack", isFollowedBack);
////
////                return userInfo;
////            });
////        }
////
////
////        /**
////         * Lấy thống kê đóng góp của user
////         */
////        public Map<String, Object> getUserContributions(String username) {
////            User user = userRepository.findByUsername(username)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
////
////            // Đếm số bài viết
////            long postCount = postRepository.countByUserIDAndStatus(user, EntityStatus.ACTIVE);
////
////            // Tổng likes nhận được từ tất cả bài viết
////            Long totalLikes = postRepository.getTotalLikesByUser(user);
////
////            Map<String, Object> contributions = new HashMap<>();
////            contributions.put("postCount", postCount);
////            contributions.put("points", user.getPoints());
////            contributions.put("level", user.getLevel());
////            contributions.put("followersCount", user.getFollowersCount());
////            contributions.put("followingCount", user.getFollowingCount());
////            contributions.put("totalLikes", totalLikes != null ? totalLikes : 0);
////
////            return contributions;
////        }
//////        public ResponseObject<PageableObject<PostResponse>> getSharedPosts(String username, int page, int size) {
//////            // 🔹 Tìm user theo username
//////            User user = userRepository.findByUsername(username)
//////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
//////
//////            Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdDate"));
//////
//////            Page<Post> posts = postRepository.findByUserIDAndStatus(user, EntityStatus.ACTIVE, pageable);
//////
//////            Page<PostResponse> postResponses = posts.map(PostResponse::new);
//////
//////            PageableObject<PostResponse> pageableObject = new PageableObject<>(postResponses);
//////
//////            return new ResponseObject<>(pageableObject, "Lấy danh sách bài viết thành công.");
//////        }
////
////        /**
////         * Tìm kiếm người dùng theo fullName hoặc username (không phân biệt hoa thường)
////         */
////        public List<Map<String, Object>> searchUsers(String keyword, String currentUserId) {
////            if (keyword == null || keyword.trim().isEmpty()) {
////                throw new ApiException("Từ khóa tìm kiếm không được để trống", "KEYWORD_REQUIRED");
////            }
////
////            List<User> users = userRepository.findByFullNameContainingIgnoreCaseOrUsernameContainingIgnoreCase(keyword, keyword);
////
////            User currentUser = userRepository.findById(currentUserId)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng hiện tại", "USER_NOT_FOUND"));
////
////            return users.stream()
////                    .filter(u -> !u.getId().equals(currentUserId)) // Ẩn bản thân khỏi kết quả
////                    .map(u -> {
////                        Map<String, Object> map = new HashMap<>();
////                        map.put("id", u.getId());
////                        map.put("username", u.getUsername());
////                        map.put("fullName", u.getFullName());
////                        map.put("profileImageURL", u.getProfileImageURL());
////
////                        boolean isFollowing = followerRepository.existsByUserIDAndFollowingUserIDAndStatus(
////                                currentUser, u, EntityStatus.ACTIVE
////                        );
////                        boolean isFollowedBy = followerRepository.existsByUserIDAndFollowingUserIDAndStatus(
////                                u, currentUser, EntityStatus.ACTIVE
////                        );
////
////                        map.put("isFollowing", isFollowing);
////                        map.put("isFollowedBy", isFollowedBy);
////                        map.put("isMutualFollow", isFollowing && isFollowedBy);
////
////                        return map;
////                    })
////                    .toList();
////        }
////        public UserResponse getUserProfileByUsername(String username) {
////            Optional<User> userOpt = userRepository.findByUsername(username);
////            if (userOpt.isEmpty()) {
////                throw new RuntimeException("Không tìm thấy người dùng có username: " + username);
////            }
////
////            User user = userOpt.get();
////
////            return UserResponse.builder()
////                    .id(user.getId())
////                    .username(user.getUsername())
////                    .email(user.getEmail())
////                    .fullName(user.getFullName())
////                    .role(user.getRole())
////                    .bio(user.getBio())
////                    .profileImageURL(user.getProfileImageURL())
////                    .coverImageURL(user.getCoverImageURL())
////                    .major(user.getMajor())
////                    .points(user.getPoints())
////                    .level(user.getLevel())
////                    .followersCount(user.getFollowersCount())
////                    .followingCount(user.getFollowingCount())
////                    .build();
////        }
////        public Page<Map<String, Object>> getFollowersListByUsername(String username, int page, int size) {
////            User targetUser = userRepository.findByUsername(username)
////                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
////
////            Pageable pageable = PageRequest.of(page, size);
////            Page<User> followers = followerRepository.findFollowers(targetUser, EntityStatus.ACTIVE, pageable);
////
////            return followers.map(user -> Map.of(
////                    "id", user.getId(),
////                    "username", user.getUsername(),
////                    "fullName", user.getFullName(),
////                    "profileImageURL", user.getProfileImageURL()
////            ));
////        }
////
////        public Page<Map<String, Object>> getFollowingListByUsername(String username, int page, int size) {
////            User targetUser = userRepository.findByUsername(username)
////                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
////
////            Pageable pageable = PageRequest.of(page, size);
////            Page<User> following = followerRepository.findFollowing(targetUser, EntityStatus.ACTIVE, pageable);
////
////            return following.map(user -> Map.of(
////                    "id", user.getId(),
////                    "username", user.getUsername(),
////                    "fullName", user.getFullName(),
////                    "profileImageURL", user.getProfileImageURL()
////            ));
////        }
////        public boolean isFollowing(String currentUserId, String targetUserId) {
////            User currentUser = userRepository.findById(currentUserId)
////                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng hiện tại"));
////            User targetUser = userRepository.findById(targetUserId)
////                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng cần kiểm tra"));
////
////            return followerRepository.existsByUserIDAndFollowingUserIDAndStatus(
////                    currentUser, targetUser, EntityStatus.ACTIVE
////            );
////        }
////
////        public Page<Post> getUserPosts(String username, int page, int size) {
////            User user = userRepository.findByUsername(username)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
////
////            Pageable pageable = PageRequest.of(page, size, Sort.by("createdDate").descending());
////            return postRepository.findByUserIDAndStatus(user, EntityStatus.ACTIVE, pageable);
////        }
////
////        /** ✅ Trả về danh sách bài viết theo username (định dạng đẹp cho frontend) */
////        public ResponseObject<PageableObject<PostResponse>> getSharedPosts(String username, int page, int size) {
////            User user = userRepository.findByUsername(username)
////                    .orElseThrow(() -> new ApiException("Không tìm thấy người dùng", "USER_NOT_FOUND"));
////
////            Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdDate"));
////            Page<Post> posts = postRepository.findByUserIDAndStatus(user, EntityStatus.ACTIVE, pageable);
////            Page<PostResponse> postResponses = posts.map(PostResponse::new);
////
////            PageableObject<PostResponse> pageableObject = new PageableObject<>(postResponses);
////            return new ResponseObject<>(pageableObject, "Lấy danh sách bài viết thành công");
////        }
////
////
////    }
