package com.beeknowledge.core.user.search.fulltext.controller;

import com.beeknowledge.core.user.search.fulltext.dto.FulltextSearchResult;
import com.beeknowledge.core.user.search.fulltext.service.SearchFulltextService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user/search")
@RequiredArgsConstructor
public class SearchFulltextController {

    private final SearchFulltextService fulltextSearchService;

    /**
     * 🔍 API: Search toàn bộ hoặc theo từng loại
     *
     * Ví dụ:
     * - /api/search/fulltext?keyword=java        → search toàn bộ
     * - /api/search/fulltext?type=user&keyword=dev → chỉ search user
     * - /api/search/fulltext?type=post&keyword=spring&tagSlug=backend → search post theo tag
     */
    @GetMapping("/fulltext")
    public ResponseEntity<FulltextSearchResult> search(
            @RequestParam(required = false) String type,       // post | user | tag | major | null
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String tagSlug,
            @RequestParam(required = false) String majorSlug,
            @RequestParam(required = false) String sort,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        if (type != null && !type.isEmpty()) {
            return ResponseEntity.ok(
                    fulltextSearchService.searchByType(type, keyword, tagSlug, majorSlug, sort, page, size)
            );
        } else {
            return ResponseEntity.ok(
                    fulltextSearchService.searchAll(keyword, tagSlug, majorSlug, sort, page, size)
            );
        }
    }
}




//package com.beeknowledge.core.user.search.fulltext.controller;
//
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextSearchResult;
//import com.beeknowledge.core.user.search.fulltext.service.SearchFulltextService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/v1/user/search")
//@RequiredArgsConstructor
//public class SearchFulltextController {
//
//    private final SearchFulltextService searchFulltextService;
//
//    /**
//     * Tìm kiếm tổng hợp (posts, users, tags, majors) với phân trang
//     */
//    @GetMapping("/fulltext")
//    public FulltextSearchResult searchAll(
//            @RequestParam("key") String keyword,
//            @RequestParam(value = "page", defaultValue = "0") int page,
//            @RequestParam(value = "size", defaultValue = "20") int size
//    ) {
//        return searchFulltextService.searchFullText(keyword, page, size);
//    }
//}
