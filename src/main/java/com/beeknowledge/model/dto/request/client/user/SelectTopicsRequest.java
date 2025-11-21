package com.beeknowledge.model.dto.request.client.user;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class SelectTopicsRequest {

    @NotEmpty(message = "Please select at least one topic")
    @Size(min = 1, max = 10, message = "You can select between 1 and 10 topics")
    private List<Integer> tagIds;
}