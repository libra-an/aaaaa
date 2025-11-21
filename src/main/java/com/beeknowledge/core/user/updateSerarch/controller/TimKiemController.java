package com.beeknowledge.core.user.updateSerarch.controller;

import com.beeknowledge.core.profile.service.PostService;
import com.beeknowledge.core.user.updateSerarch.service.iml.PostSearchServiceIml;
import com.beeknowledge.model.dto.request.PostSearchRequest;
import com.beeknowledge.model.dto.response.PostSearchResponse;
import com.beeknowledge.util.ResponseObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/search/post")
public class TimKiemController {
    @Autowired
    private PostSearchServiceIml postService;

    /**
     * API: /api/v1/posts/search
     * Xử lý yêu cầu tìm kiếm bài viết và trả về kết quả dưới dạng ResponseObject (Không dùng ResponseEntity).
     */
    @GetMapping("/search")
    public ResponseObject<Page<PostSearchResponse>> searchPosts(PostSearchRequest request) {

        // 1. Thực hiện tìm kiếm
        Page<PostSearchResponse> results = postService.searchPosts(request);

        // 2. Đánh giá và trả về ResponseObject
        if (results.getTotalElements() == 0) {
            return ResponseObject.error("Không tìm thấy bài viết nào phù hợp với tiêu chí tìm kiếm.");
        }
        String successMessage = String.format(
                "Tìm kiếm thành công, hiển thị %d/%d bài viết trên tổng số %d trang.",
                results.getContent().size(),
                results.getTotalElements(),
                results.getTotalPages()
        );

        // Trả về ResponseObject<Page<PostResponse>>
        return ResponseObject.success(results, successMessage);
    }
}
