package com.beeknowledge.core.profile.controller;

import com.beeknowledge.core.profile.service.UserProfileService;
import com.beeknowledge.model.dto.request.client.user.UserProfileUpdateRequestDTO;
import com.beeknowledge.model.dto.response.client.user.PostFeedDTO;
import com.beeknowledge.model.dto.response.client.user.UserFollowerDTO;
import com.beeknowledge.model.dto.response.client.user.UserFrofileResponse;
import com.beeknowledge.util.ResponseObject;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/profile-user")
public class UserProfileController {

    @Autowired
    private UserProfileService userProfileService;

    @GetMapping("/trang-ca-nhan")
    public ResponseObject<?> getUserProfile(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "").trim();
        UserFrofileResponse profile = userProfileService.TrangCaNhan(token);
        return new ResponseObject<>(profile, "Hiển thị trang cá nhân thành công");
    }
    @GetMapping("/nguoi-theo-doi")
    public ResponseObject<?> getDanhSachNguoiTheoDoi(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "").trim();
        List<UserFollowerDTO> followers = userProfileService.getDanhSachNguoiTheoDoi(token);
        return new ResponseObject<>(followers, "Lấy danh sách người theo dõi thành công");
    }
    @GetMapping("/dang-theo-doi")
    public ResponseObject<?> getDanhSachDangTheoDoi(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "").trim();
        List<UserFollowerDTO> following = userProfileService.getDanhSachDangTheoDoi(token);
        return new ResponseObject<>(following, "Lấy danh sách đang theo dõi thành công");
    }
    @GetMapping("/{userId}")
    public ResponseObject<UserFrofileResponse> getUserProfile(
            @PathVariable UUID userId,
            @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "").trim();
        UserFrofileResponse profile = userProfileService.getTrangCaNhanKhac(userId, token);
        return new ResponseObject<>(profile, "Lấy thông tin trang cá nhân thành công");
    }
    @PutMapping("/update")
    public ResponseObject<UserFrofileResponse> updateMyProfile(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody UserProfileUpdateRequestDTO requestDTO) {
        String token = authHeader.replace("Bearer ", "").trim();
        UserFrofileResponse updatedProfile = userProfileService.updateTrangCaNhan(token, requestDTO);
        return new ResponseObject<>(updatedProfile, "Cập nhật trang cá nhân thành công");
    }
    @PostMapping("/{userId}/follow")
    public ResponseEntity<ResponseObject<?>> followUser(
            @PathVariable("userId") UUID userToFollowId,
            @RequestHeader("Authorization") String authHeader) {

        try {
            String token = authHeader.replace("Bearer ", "").trim();
            userProfileService.followUser(token, userToFollowId);
            return ResponseEntity.ok(
                    new ResponseObject<>(true, "Theo dõi người dùng thành công")
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    new ResponseObject<>(false, e.getMessage())
            );
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                    new ResponseObject<>(false, e.getMessage())
            );
        } catch (jakarta.persistence.EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseObject<>(false, "Không tìm thấy người dùng")
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseObject<>(false, "Có lỗi xảy ra khi theo dõi người dùng")
            );
        }
    }

    @DeleteMapping("/{userId}/follow")
    public ResponseEntity<ResponseObject<?>> unfollowUser(
            @PathVariable("userId") UUID userToUnfollowId,
            @RequestHeader("Authorization") String authHeader) {

        try {
            String token = authHeader.replace("Bearer ", "").trim();
            userProfileService.unfollowUser(token, userToUnfollowId);
            return ResponseEntity.ok(
                    new ResponseObject<>(true, "Bỏ theo dõi người dùng thành công")
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    new ResponseObject<>(false, e.getMessage())
            );
        } catch (jakarta.persistence.EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseObject<>(false, "Bạn chưa theo dõi người dùng này")
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseObject<>(false, "Có lỗi xảy ra khi bỏ theo dõi người dùng")
            );
        }
    }

    @GetMapping("/{userId}/followers")
    public ResponseEntity<ResponseObject<?>> getFollowersOfUser(
            @PathVariable("userId") UUID profileUserId,
            @RequestHeader("Authorization") String authHeader) {
        try {
            List<UserFollowerDTO> followersList = userProfileService.getFollowersByUserId(profileUserId);

            return ResponseEntity.ok(
                    new ResponseObject<>(followersList, "Lấy danh sách người theo dõi thành công")
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseObject<>(false, "Có lỗi xảy ra khi lấy danh sách người theo dõi")
            );
        }
    }
    @GetMapping("/{userId}/following")
    public ResponseEntity<ResponseObject<?>> getFollowingOfUser(
            @PathVariable("userId") UUID profileUserId,
            @RequestHeader("Authorization") String authHeader) {
        try {
            List<UserFollowerDTO> followingList = userProfileService.getFollowingByUserId(profileUserId);

            return ResponseEntity.ok(
                    new ResponseObject<>(followingList, "Lấy danh sách đang theo dõi thành công" )
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseObject<>(false, "Có lỗi xảy ra khi lấy danh sách đang theo dõi")
            );
        }
    }
    @GetMapping("/liked-posts")
    public ResponseEntity<ResponseObject<?>> getLikedPosts(
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "").trim();
            List<PostFeedDTO> likedPosts = userProfileService.getDanhSachBaiVietDaThich(token);

            return ResponseEntity.ok(
                    new ResponseObject<>(likedPosts, "Lấy danh sách bài viết đã thích thành công" )
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseObject<>(false, "Có lỗi xảy ra khi lấy danh sách")
            );
        }
    }
    @GetMapping("/shared-posts")
    public ResponseEntity<ResponseObject<?>> getMySharedPosts(
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "").trim();
            List<PostFeedDTO> sharedPosts = userProfileService.getDanhSachBaiVietDaChiaSe(token);

            return ResponseEntity.ok(
                    new ResponseObject<>(sharedPosts, "Lấy danh sách bài viết đã chia sẻ thành công")
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseObject<>(false, "Có lỗi xảy ra khi lấy danh sách")
            );
        }
    }
    @GetMapping("/{userId}/shared-posts")
    public ResponseEntity<ResponseObject<?>> getSharedPostsOfUser(
            @PathVariable("userId") UUID profileUserId,
            @RequestHeader("Authorization") String authHeader) {
        try {
            List<PostFeedDTO> sharedPosts = userProfileService.getSharedPostsByUserId(profileUserId);

            return ResponseEntity.ok(
                    new ResponseObject<>(sharedPosts, "Lấy danh sách bài viết đã chia sẻ thành công")
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseObject<>(false, "Có lỗi xảy ra khi lấy danh sách")
            );
        }
    }
}
