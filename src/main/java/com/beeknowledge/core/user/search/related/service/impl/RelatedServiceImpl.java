package com.beeknowledge.core.user.search.related.service.impl;

import com.beeknowledge.core.user.search.filter.model.response.SearchPostResponse;
import com.beeknowledge.core.user.search.related.model.RelatedPostResponse;
import com.beeknowledge.core.user.search.related.repository.RelatedPostRepository;
import com.beeknowledge.core.user.search.related.repository.RelatedFollowRepository;
import com.beeknowledge.core.user.search.related.service.RelatedService;
import com.beeknowledge.model.dto.response.client.post.PostResponse;
import com.beeknowledge.entity.Post;
import lombok.RequiredArgsConstructor;
import org.hibernate.ResourceClosedException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RelatedServiceImpl implements RelatedService {

    private final RelatedFollowRepository relatedFollowRepository;
    private final RelatedPostRepository relatedPostRepository;

    /**
     * Lấy danh sách bài viết từ những người mà user đang theo dõi
     * @param userId  ID của người đang đăng nhập
     * @param popular nếu true -> gợi ý bài hot (sắp xếp theo viewCount)
     */
    @Override
    public List<RelatedPostResponse> getFollowRecommendations(UUID userId, boolean popular) {
        Pageable limit = PageRequest.of(0, 20);
        List<Post> posts = popular
                ? relatedPostRepository.findPopularPostsByFollowing(userId, limit)
                : relatedPostRepository.findPostsByFollowing(userId, limit);

        return posts.stream()
                .map(RelatedPostResponse::new)
                .collect(Collectors.toList());
    }

    /**
     * Lấy danh sách bài viết liên quan theo tag của bài hiện tại
     * @param postId ID bài viết hiện tại
     */
    @Override
    public List<RelatedPostResponse> getRelatedPosts(UUID postId) {
        Post currentPost = relatedPostRepository.findById(postId)
                .orElseThrow(() -> new ResourceClosedException("Post not found"));

        // Lấy tag đầu tiên của bài (nếu có nhiều tag)
        if (currentPost.getPostTags().isEmpty()) {
            return List.of(); // không có tag -> không có bài liên quan
        }

        Integer tagId = currentPost.getPostTags().iterator().next().getTag().getId();
        Pageable limit = PageRequest.of(0, 5);

        List<Post> relatedPosts = relatedPostRepository.findRelatedPostsByTag(tagId, postId, limit);

        return relatedPosts.stream()
                .map(RelatedPostResponse::new)
                .collect(Collectors.toList());
    }

    /**
     * Lấy feed cho user: bao gồm bài của chính user + bài của following
     * @param userId ID người dùng
     * @param page trang hiện tại
     * @param size số lượng bài trên 1 trang
     */
    @Override
    public List<RelatedPostResponse> getFeedForUser(UUID userId, int page, int size) {
        Page<Post> postsPage = relatedPostRepository.findFeedForUser(userId, PageRequest.of(page, size));

        return postsPage.stream()
                .map(RelatedPostResponse::new)
                .collect(Collectors.toList());
    }
}

