package com.beeknowledge.repository;

import com.beeknowledge.entity.Report;
import com.beeknowledge.model.enums.ReportStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Report Repository
 */
@Repository
public interface ReportRepository extends JpaRepository<Report, UUID> {

    /**
     * Lấy reports theo status (có phân trang)
     */
    Page<Report> findByStatusOrderByCreatedAtDesc(ReportStatus status, Pageable pageable);

    /**
     * Lấy reports của 1 user (người báo cáo)
     */
    Page<Report> findByReporterIdOrderByCreatedAtDesc(UUID reporterId, Pageable pageable);

    /**
     * Lấy reports về 1 post
     */
    Page<Report> findByReportedPostIdOrderByCreatedAtDesc(UUID postId, Pageable pageable);

    /**
     * Lấy reports về 1 comment
     */
    Page<Report> findByReportedCommentIdOrderByCreatedAtDesc(UUID commentId, Pageable pageable);

    /**
     * Lấy reports về 1 user (người bị báo cáo)
     */
    Page<Report> findByReportedUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);

    /**
     * Đếm số pending reports
     */
    long countByStatus(ReportStatus status);
}