package com.beeknowledge.model.dto.response.client.user;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TagResponse {
    private Integer id;
    private String name;
    private String slug;
    private String iconUrl;
    private String description;
}