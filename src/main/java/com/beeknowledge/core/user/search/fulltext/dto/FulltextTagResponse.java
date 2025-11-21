package com.beeknowledge.core.user.search.fulltext.dto;

import lombok.Data;

@Data
public class FulltextTagResponse {
    private Integer id;
    private String name;
    private String slug;
    private String iconUrl;
    private String description;
    private Double score;
}
