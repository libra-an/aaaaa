package com.beeknowledge.core.user.search.filter.service.impl;

import com.beeknowledge.core.user.search.filter.model.response.SearchPostResponse;
import com.beeknowledge.core.user.search.filter.repository.SearchPostRepository;
import com.beeknowledge.core.user.search.filter.repository.SearchPostSpecifications;
import com.beeknowledge.core.user.search.filter.service.SearchPostService;

import com.beeknowledge.entity.Post;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchPostServiceImpl implements SearchPostService {

    private final SearchPostRepository searchPostRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Page<SearchPostResponse> searchPosts(String keyword, String tag, String major,
                                                int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size);

        // Gọi hàm riêng xử lý sort nâng cao
        Page<Post> postPage = findPostsDynamic(keyword, tag, major, sortBy, pageable);

        // map sang response
        return postPage.map(SearchPostResponse::new);
    }

    /**
     * Tạo JPQL động theo filter và sort
     */
    private Page<Post> findPostsDynamic(String keyword, String tag, String major,
                                        String sortBy, Pageable pageable) {

        // 1) Build specification từ SearchPostSpecifications (bạn đã có)
        Specification<Post> spec = Specification.where(null);
        if (keyword != null && !keyword.isBlank()) spec = spec.and(SearchPostSpecifications.hasKeyword(keyword));
        if (tag != null && !tag.isBlank()) spec = spec.and(SearchPostSpecifications.hasTag(tag));
        if (major != null && !major.isBlank()) spec = spec.and(SearchPostSpecifications.hasMajor(major));

        // 2) Lấy danh sách ID (hoặc Post) đã lọc bởi spec
        List<Post> filteredPosts = searchPostRepository.findAll(spec);
        if (filteredPosts.isEmpty()) {
            return new PageImpl<>(Collections.emptyList(), pageable, 0);
        }

        // Nếu muốn chỉ lấy id để nhẹ hơn:
        List<Object> postIds = filteredPosts.stream()
                .map(Post::getId)
                .collect(Collectors.toList());

        // 3) Build JPQL động để tính COUNT và sort, nhưng chỉ áp dụng trên filtered posts
        StringBuilder jpql = new StringBuilder("""
                    SELECT p
                    FROM Post p
                    LEFT JOIN p.likes l
                    LEFT JOIN p.comments c
                    WHERE p IN :filteredPosts
                """);

        // GROUP BY required because of COUNT in ORDER BY
        jpql.append(" GROUP BY p.id ");

        switch (sortBy == null ? "new" : sortBy.toLowerCase()) {
            case "like" -> jpql.append(" ORDER BY COUNT(DISTINCT l.id) DESC ");
            case "comment" -> jpql.append(" ORDER BY COUNT(DISTINCT c.id) DESC ");
            case "hot" -> jpql.append(" ORDER BY (COUNT(DISTINCT l.id) + COUNT(DISTINCT c.id)) DESC ");
            default -> jpql.append(" ORDER BY p.createdAt DESC ");
        }

        // 4) Create and run query
        TypedQuery<Post> query = entityManager.createQuery(jpql.toString(), Post.class);
        query.setParameter("filteredPosts", postIds);

        // total: chạy count query tương ứng (tách biệt) để tránh load tất cả resultList trước phân trang
        // Count bằng kích thước filteredPosts là chính xác (vì filteredPosts đã là kết quả filter trước sort)
        int total = postIds.size();

        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<Post> resultPosts = query.getResultList();

        return new PageImpl<>(resultPosts, pageable, total);
    }
}
