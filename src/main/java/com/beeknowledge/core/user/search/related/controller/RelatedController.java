package com.beeknowledge.core.user.search.related.controller;

import com.beeknowledge.core.user.search.filter.model.response.SearchPostResponse;
import com.beeknowledge.core.user.search.related.model.RelatedPostResponse;
import com.beeknowledge.model.dto.response.client.post.PostResponse;
import com.beeknowledge.core.user.search.related.service.RelatedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user/search")
@RequiredArgsConstructor
public class RelatedController {

    private final RelatedService relatedService;

    /**
     * Gợi ý bài viết theo người theo dõi (following)
     */
    @GetMapping("/{userId}/following")
    public ResponseEntity<List<RelatedPostResponse>> getFollowRecommendations(
            @PathVariable String userId,
            @RequestParam(defaultValue = "false") boolean popular
    ) {
        UUID uuid = UUID.fromString(userId);
        List<RelatedPostResponse> result = relatedService.getFollowRecommendations(uuid, popular);
        return ResponseEntity.ok(result);
    }

    /**
     * gợi ý bài viết liên quan theo tag
     */
    @GetMapping("/{postId}/related")
    public ResponseEntity<List<RelatedPostResponse>> getRelatedPosts(@PathVariable String postId) {
        UUID uuid = UUID.fromString(postId);
        List<RelatedPostResponse> related = relatedService.getRelatedPosts(uuid);
        return ResponseEntity.ok(related);
    }

    /**
     * Lấy feed bài viết của user + following
     */
    @GetMapping("/{userId}/feed")
    public ResponseEntity<List<RelatedPostResponse>> getFeed(
            @PathVariable String userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        UUID uuid = UUID.fromString(userId);
        List<RelatedPostResponse> feed = relatedService.getFeedForUser(uuid, page, size);
        return ResponseEntity.ok(feed);
    }
}
