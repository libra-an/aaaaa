package com.beeknowledge.core.user.search.fulltext.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserSearchFilter {
    private String keyword;      // fulltext: full_name, bio
    private String tagSlug;      // lọc theo tag
    private String majorSlug;    // lọc theo major
    private String sort;         // "newest", "follower"
    private int page;
    private int size;
}

