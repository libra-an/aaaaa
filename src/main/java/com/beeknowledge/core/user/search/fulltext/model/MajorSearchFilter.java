package com.beeknowledge.core.user.search.fulltext.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MajorSearchFilter {
    private String keyword;     // tìm theo name, slug
    private String majorSlug;   // lọc chính major
    private String sort;        // "name", "popularity"
    private int page;
    private int size;
}

