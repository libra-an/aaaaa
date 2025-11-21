package com.beeknowledge.core.user.updateSerarch.service;

import com.beeknowledge.model.dto.request.PostSearchRequest;

import com.beeknowledge.model.dto.response.PostSearchResponse;

import org.springframework.data.domain.Page;

public interface  PostSearchService {
    Page<PostSearchResponse> searchPosts(PostSearchRequest request);
}
