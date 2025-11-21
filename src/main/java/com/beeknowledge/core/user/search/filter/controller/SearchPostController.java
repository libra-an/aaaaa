package com.beeknowledge.core.user.search.filter.controller;

import com.beeknowledge.core.user.search.filter.model.response.SearchPostResponse;
import com.beeknowledge.core.user.search.filter.service.SearchPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user/search")
@RequiredArgsConstructor
public class SearchPostController {

    private final SearchPostService searchPostService;

    /**
     * API tìm kiếm bài viết có filter (keyword, tag, major)
     * và hỗ trợ sắp xếp theo các tiêu chí: new, like, comment, hot
     */
    @GetMapping("/posts")
    public ResponseEntity<Page<SearchPostResponse>> searchPosts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) String major,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "new") String sortBy
    ) {
        Page<SearchPostResponse> results = searchPostService.searchPosts(keyword, tag, major, page, size, sortBy);
        return ResponseEntity.ok(results);
    }
}
