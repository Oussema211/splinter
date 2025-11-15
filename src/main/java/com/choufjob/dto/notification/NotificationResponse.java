package com.choufjob.dto.notification;

import java.time.Instant;

public class NotificationResponse {
    private Long id;
    private String type;
    private String content;
    private boolean read;
    private Instant createdAt;

    public NotificationResponse() {}
    public NotificationResponse(Long id, String type, String content, boolean read, Instant createdAt) {
        this.id = id;
        this.type = type;
        this.content = content;
        this.read = read;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}