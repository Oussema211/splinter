package com.choufjob.dto.chat;

public class ChatRoomResponse {
    private Long id;
    private Long workerUserId;
    private Long employerUserId;
    private Long jobId;

    public ChatRoomResponse() {}
    public ChatRoomResponse(Long id, Long workerUserId, Long employerUserId, Long jobId) {
        this.id = id;
        this.workerUserId = workerUserId;
        this.employerUserId = employerUserId;
        this.jobId = jobId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getWorkerUserId() { return workerUserId; }
    public void setWorkerUserId(Long workerUserId) { this.workerUserId = workerUserId; }
    public Long getEmployerUserId() { return employerUserId; }
    public void setEmployerUserId(Long employerUserId) { this.employerUserId = employerUserId; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
}