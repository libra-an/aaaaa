package com.beeknowledge.core.user.search.fulltext.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TagSearchFilter {
    private String keyword;     // tìm theo name, description
    private String tagSlug;     // lọc theo tag (nếu có)
    private String majorSlug;   // lọc theo major (qua user có tag đó)
    private String sort;        // "post_count", "name"
    private int page;
    private int size;
}

