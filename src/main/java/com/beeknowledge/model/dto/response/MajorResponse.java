package com.beeknowledge.model.dto.response;

import com.beeknowledge.entity.Major;
import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class MajorResponse {
    private Integer id;
    private String name;

}