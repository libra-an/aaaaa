package com.beeknowledge.model.enums;

/**
 * PostStatus Enum - Trạng thái bài viết
 */
public enum PostStatus {
    /**
     * PUBLISHED - Đã publish, hiển thị public
     */
    PUBLISHED,

    /**
     * DRAFT - Bản nháp, chưa publish
     */
    DRAFT,

    /**
     * PENDING - Đang chờ duyệt (nếu có moderation)
     */
    PENDING
}