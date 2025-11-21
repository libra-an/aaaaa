package com.beeknowledge.core.user.search.fulltext.dto;

import lombok.Data;
import java.util.List;

@Data
public class FulltextSearchResult {
    private List<FulltextPostResponse> posts;
    private List<FulltextUserResponse> users;
    private List<FulltextTagResponse> tags;
    private List<FulltextMajorResponse> majors;
}
