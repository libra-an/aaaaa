package com.beeknowledge.model.dto.response.client.user;

import com.beeknowledge.entity.PostMedia;
import com.beeknowledge.model.enums.MediaType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class PostMediaDTO {
    private String url;
    private String thumbnailUrl;
    private Integer orderIndex;

    public PostMediaDTO(PostMedia media) {
        this.url = media.getUrl();
        this.thumbnailUrl = media.getThumbnailUrl();
        this.orderIndex = media.getOrderIndex();
    }
}
