package com.beeknowledge.model.dto.response.client.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Page Response - Wrapper cho paginated data
 *
 * Format chuẩn:
 * {
 *   "content": [...],
 *   "pageNumber": 0,
 *   "pageSize": 20,
 *   "totalElements": 100,
 *   "totalPages": 5,
 *   "first": true,
 *   "last": false
 * }
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    /**
     * Danh sách data trong page hiện tại
     */
    private List<T> content;

    /**
     * Số thứ tự page hiện tại (0-indexed)
     * Page đầu tiên là 0, không phải 1
     */
    private Integer pageNumber;

    /**
     * Số items mỗi page
     */
    private Integer pageSize;

    /**
     * Tổng số items trong database
     */
    private Long totalElements;

    /**
     * Tổng số pages
     */
    private Integer totalPages;

    /**
     * Page hiện tại có phải page đầu tiên không
     */
    private Boolean first;

    /**
     * Page hiện tại có phải page cuối cùng không
     */
    private Boolean last;

    /**
     * Factory method - Convert từ Spring Data Page
     *
     * @param page Spring Data Page object
     * @return PageResponse với cùng kiểu dữ liệu
     */
    public static <T> PageResponse<T> of(Page<T> page) {
        return PageResponse.<T>builder()
                .content(page.getContent())
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .build();
    }
}

/**
 * Cách sử dụng trong Service + Controller:
 *
 * // Service
 * public PageResponse<PostResponse> getAllPosts(int page, int size) {
 *     Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
 *     Page<Post> postPage = postRepository.findAll(pageable);
 *
 *     // Map entities sang DTOs
 *     Page<PostResponse> responsePage = postPage.map(postMapper::toResponse);
 *
 *     return PageResponse.of(responsePage);
 * }
 *
 * // Controller
 * @GetMapping("/posts")
 * public ResponseEntity<ApiResponse<PageResponse<PostResponse>>> getPosts(
 *         @RequestParam(defaultValue = "0") int page,
 *         @RequestParam(defaultValue = "20") int size) {
 *
 *     PageResponse<PostResponse> posts = postService.getAllPosts(page, size);
 *     return ResponseEntity.ok(ApiResponse.success(posts));
 * }
 *
 * Frontend sẽ nhận:
 * {
 *   "success": true,
 *   "data": {
 *     "content": [...],
 *     "pageNumber": 0,
 *     "pageSize": 20,
 *     "totalElements": 100,
 *     "totalPages": 5,
 *     "first": true,
 *     "last": false
 *   },
 *   "timestamp": "2025-10-19T10:30:00"
 * }
 */