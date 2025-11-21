package com.beeknowledge.core.profile.service;


import com.beeknowledge.core.auth.security.JwtTokenProvider;
import com.beeknowledge.entity.Post;
import com.beeknowledge.model.dto.response.client.user.PostDTO;
import com.beeknowledge.model.enums.PostStatus;
import com.beeknowledge.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional()
    public List<PostDTO> getMyPosts(String token) {
        UUID userId = UUID.fromString(jwtTokenProvider.getUserIdFromToken(token));
        Sort sort = Sort.by(Sort.Order.desc("createdAt"));
        List<Post> postsList = postRepository.findByUserId(userId, sort);
        return postsList.stream()
                .map(PostDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<PostDTO> getPublicPostsByUserId(UUID userId) {
     Sort sort = Sort.by(
                Sort.Order.desc("isPinned"),
                Sort.Order.desc("publishedAt")
        );
        List<Post> postsList = postRepository.findByUserIdAndStatus(
                userId,
                PostStatus.PUBLISHED,
                sort
        );
        return postsList.stream()
                .map(PostDTO::new)
                .collect(Collectors.toList());
    }
    public long countPostsByUserId(UUID userId) {
        // Calls the countByUserId method added to PostRepository
        return postRepository.countByUserId(userId);
    }
}