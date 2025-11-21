package com.beeknowledge.core.user.search.filter.service;

import com.beeknowledge.core.user.search.filter.model.response.SearchPostResponse;
import org.springframework.data.domain.Page;


public interface SearchPostService {
    Page<SearchPostResponse> searchPosts(String keyword, String tag, String major,
                                         int page, int size, String sortBy);
}
