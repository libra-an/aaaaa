package com.beeknowledge.model.enums;

// package com.beeknowledge.model.enums;

public enum PostSortBy {
    NEWEST("publishedAt", "desc"),
    POPULAR("viewCount", "desc"),  // Phổ biến (Ví dụ: theo lượt xem)
    SCORE("score", "desc");        // Điểm (Ví dụ: theo tổng điểm tương tác)

    private final String field;
    private final String direction;

    PostSortBy(String field, String direction) {
        this.field = field;
        this.direction = direction;
    }

    public String getField() {
        return field;
    }

    public String getDirection() {
        return direction;
    }
}