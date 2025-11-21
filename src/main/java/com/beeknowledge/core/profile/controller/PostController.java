package com.beeknowledge.core.profile.controller;

import com.beeknowledge.core.profile.service.PostService;
// Import ResponseObject của bạn
import com.beeknowledge.model.dto.response.client.user.PostDTO;
import com.beeknowledge.util.ResponseObject;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List; // Thêm import này
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;
    @GetMapping("/my-posts")
    public ResponseObject<?> getMyPosts(
            @RequestHeader("Authorization") String authHeader
    ) {
        String token = authHeader.replace("Bearer ", "").trim();
        List<PostDTO> myPosts = postService.getMyPosts(token);
        return new ResponseObject<>(myPosts, "Lấy danh sách bài viết của bạn thành công");
    }

    @GetMapping("/user/{userId}")
    public ResponseObject<?> getPostsByUser(
            @PathVariable UUID userId
    ) {
        List<PostDTO> userPosts = postService.getPublicPostsByUserId(userId);
        return new ResponseObject<>(userPosts, "Lấy danh sách bài viết thành công");
    }
}
