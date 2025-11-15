package com.choufjob.dto.savedjob;

public class SavedJobResponse {
    private Long id;
    private Long jobId;

    public SavedJobResponse() {}
    public SavedJobResponse(Long id, Long jobId) {
        this.id = id;
        this.jobId = jobId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
}