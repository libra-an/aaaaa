package com.beeknowledge.core.user.search.fulltext.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PostSearchFilter {
    private String keyword;     // từ khóa fulltext
    private String tagSlug;     // lọc theo tag
    private String majorSlug;   // lọc theo major
    private String sort;        // "newest", "like", "comment", "hot"
    private int page;
    private int size;
}

