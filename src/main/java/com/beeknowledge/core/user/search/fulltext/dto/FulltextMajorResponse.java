package com.beeknowledge.core.user.search.fulltext.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FulltextMajorResponse {
    private Integer id;

    private String name;

    private String slug;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Double score;
}
