package com.choufjob.dto.report;

import java.time.Instant;

public class ReportResponse {
    private Long id;
    private Long reporterUserId;
    private Long targetUserId;
    private Long targetJobId;
    private String type;
    private String status;
    private String content;
    private Instant createdAt;

    public ReportResponse() {}
    public ReportResponse(Long id, Long reporterUserId, Long targetUserId, Long targetJobId, String type, String status, String content, Instant createdAt) {
        this.id = id;
        this.reporterUserId = reporterUserId;
        this.targetUserId = targetUserId;
        this.targetJobId = targetJobId;
        this.type = type;
        this.status = status;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getReporterUserId() { return reporterUserId; }
    public void setReporterUserId(Long reporterUserId) { this.reporterUserId = reporterUserId; }
    public Long getTargetUserId() { return targetUserId; }
    public void setTargetUserId(Long targetUserId) { this.targetUserId = targetUserId; }
    public Long getTargetJobId() { return targetJobId; }
    public void setTargetJobId(Long targetJobId) { this.targetJobId = targetJobId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}