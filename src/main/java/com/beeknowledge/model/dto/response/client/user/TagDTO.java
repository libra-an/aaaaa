package com.beeknowledge.model.dto.response.client.user;

import com.beeknowledge.entity.Tag;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TagDTO {
    private String name;

    public TagDTO(Tag tag) {
        this.name = tag.getName();
    }
}