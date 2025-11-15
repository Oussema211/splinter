package com.choufjob.dto.match;

import jakarta.validation.constraints.NotNull;

public class SwipeRequest {
    @NotNull
    private Long jobId;

    @NotNull
    private Boolean like; // true = like, false = dislike

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public Boolean getLike() { return like; }
    public void setLike(Boolean like) { this.like = like; }
}