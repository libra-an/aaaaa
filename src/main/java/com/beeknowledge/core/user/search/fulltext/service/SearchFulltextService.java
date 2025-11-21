package com.beeknowledge.core.user.search.fulltext.service;

import com.beeknowledge.core.user.search.fulltext.dto.FulltextPostResponse;
import com.beeknowledge.core.user.search.fulltext.dto.FulltextSearchResult;
import org.springframework.data.domain.Page;

public interface SearchFulltextService {

//    FulltextSearchResult searchFullText(String keyword, int page, int size);

    FulltextSearchResult searchAll(String keyword, String tagSlug, String majorSlug, String sort, int page, int size);

    FulltextSearchResult searchByType(String type, String keyword, String tagSlug, String majorSlug, String sort, int page, int size);
}
