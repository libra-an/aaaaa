package com.beeknowledge.model.enums;

/**
 * ReportStatus Enum - Trạng thái báo cáo
 */
public enum ReportStatus {
    /**
     * PENDING - Đang chờ xử lý
     */
    PENDING,

    /**
     * RESOLVED - Đã xử lý (chấp nhận report, xóa content/ban user)
     */
    RESOLVED,

    /**
     * DISMISSED - Từ chối (report không hợp lệ)
     */
    DISMISSED
}