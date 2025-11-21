package com.beeknowledge.core.user.search.related.model;



import com.beeknowledge.entity.User;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorResponse {
    private UUID id;
    private String fullName;
    private String profileImageUrl;
    private long postCount;

    public AuthorResponse(User user) {
        if (user == null) return;
        this.id = user.getId();
        this.fullName = user.getFullName();
        this.profileImageUrl = user.getProfileImageUrl();
        this.postCount = user.getPosts() != null ? user.getPosts().size() : 0;
    }
}

