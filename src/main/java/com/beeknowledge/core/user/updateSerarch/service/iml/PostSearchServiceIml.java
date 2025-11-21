package com.beeknowledge.core.user.updateSerarch.service.iml;

import com.beeknowledge.core.user.updateSerarch.service.PostSearchService;
import com.beeknowledge.entity.Post;
import com.beeknowledge.model.dto.request.PostSearchRequest;
import com.beeknowledge.model.dto.response.PostSearchResponse;
import com.beeknowledge.model.dto.response.TagResponse;
import com.beeknowledge.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostSearchServiceIml implements PostSearchService {
    @Autowired
    private PostRepository postRepository;

    @Override
    public Page<PostSearchResponse> searchPosts(PostSearchRequest request) {
        // 1. Kết hợp các Specification
        Specification<Post> spec = Specification.where(PostRepository.Specs.isPublished())
                .and(PostRepository.Specs.hasMajor(request.getMajorId()))
                .and(PostRepository.Specs.hasSubject(request.getSubjectId()))
                .and(PostRepository.Specs.hasKeyword(request.getKeyword()));

        // 2. Thực hiện truy vấn phân trang và sắp xếp
        Page<Post> postPage = postRepository.findAll(spec, request.getPageable());

        // 3. Ánh xạ sang Response DTO (PostResponse)
        return postPage.map(post -> {
            String specialization = post.getUser().getSpecialization() != null
                    ? post.getUser().getSpecialization().getName()
                    : "Chưa xác định";

            List<TagResponse> tags = post.getPostTags().stream()
                    .map(pt -> TagResponse.builder()
                            .id(pt.getTag().getId())
                            .name(pt.getTag().getName())
                            .slug(pt.getTag().getSlug())
                            .build())
                    .collect(Collectors.toList());

            return PostSearchResponse.builder()
                    .postId(post.getId().toString())
                    .title(post.getTitle())
                    .slug(post.getSlug())
                    .thumbnailUrl(post.getThumbnailUrl())
                    .viewCount(post.getViewCount())
                    .publishedTimeAgo(PostSearchResponse.calculateTimeAgo(post.getPublishedAt()))
                    .authorName(post.getUser().getFullName())
                    .authorProfileUrl(post.getUser().getProfileImageUrl())
                    .authorSpecialization(specialization)
                    .authorRole(post.getUser().getRole().name())
                    .likeCount((long) post.getLikes().size())
                    .commentCount((long) post.getComments().size())
                    .tags(tags)
                    .build();
        });
    }
}
