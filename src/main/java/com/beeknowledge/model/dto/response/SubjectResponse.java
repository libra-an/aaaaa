package com.beeknowledge.model.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SubjectResponse {
    private Integer id;
    private String name;
    private String code;
}
