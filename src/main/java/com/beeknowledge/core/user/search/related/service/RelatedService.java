package com.beeknowledge.core.user.search.related.service;


import com.beeknowledge.core.user.search.filter.model.response.SearchPostResponse;
import com.beeknowledge.core.user.search.related.model.RelatedPostResponse;
import com.beeknowledge.model.dto.response.client.post.PostResponse;

import java.util.List;
import java.util.UUID;

public interface RelatedService {

//    List<PostResponse> getFollowRecommendations(String userId, boolean popular);

    List<RelatedPostResponse> getFollowRecommendations(UUID userId, boolean popular);
    List<RelatedPostResponse> getRelatedPosts(UUID postId);
    List<RelatedPostResponse> getFeedForUser(UUID userId, int page, int size);
}
