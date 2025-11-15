package com.choufjob.dto.match;

public class MatchResponse {
    private Long jobId;
    private String status; // LIKED, DISLIKED, MATCHED

    public MatchResponse() {}
    public MatchResponse(Long jobId, String status) {
        this.jobId = jobId;
        this.status = status;
    }

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}