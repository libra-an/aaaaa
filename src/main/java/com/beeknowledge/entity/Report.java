package com.beeknowledge.entity;

import com.beeknowledge.entity.base.PrimaryEntity;
import com.beeknowledge.model.enums.ReportStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reports", indexes = {
        @Index(name = "idx_report_status", columnList = "status"),
        @Index(name = "idx_report_reporter", columnList = "reporter_user_id"),
        @Index(name = "idx_report_created", columnList = "created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Report extends PrimaryEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporter_user_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_report_reporter"))
    private User reporter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reported_post_id",
            foreignKey = @ForeignKey(name = "fk_report_post"))
    private Post reportedPost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reported_comment_id",
            foreignKey = @ForeignKey(name = "fk_report_comment"))
    private Comment reportedComment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reported_user_id",
            foreignKey = @ForeignKey(name = "fk_report_user"))
    private User reportedUser;

    @Column(name = "reason", nullable = false, columnDefinition = "TEXT")
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private ReportStatus status = ReportStatus.PENDING;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resolver_admin_id",
            foreignKey = @ForeignKey(name = "fk_report_resolver"))
    private User resolverAdmin;

    public void resolve(User admin) {
        this.status = ReportStatus.RESOLVED;
        this.resolvedAt = LocalDateTime.now();
        this.resolverAdmin = admin;
    }

    public void dismiss(User admin) {
        this.status = ReportStatus.DISMISSED;
        this.resolvedAt = LocalDateTime.now();
        this.resolverAdmin = admin;
    }
}
