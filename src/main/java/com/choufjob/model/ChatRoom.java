package com.choufjob.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "chat_rooms", indexes = {
        @Index(name = "idx_chat_room_job_id", columnList = "job_id"),
        @Index(name = "idx_chat_room_worker_user_id", columnList = "worker_user_id"),
        @Index(name = "idx_chat_room_employer_user_id", columnList = "employer_user_id")
})
public class ChatRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id")
    private Job job;

    @Column(name = "worker_user_id", nullable = false)
    private Long workerUserId;

    @Column(name = "employer_user_id", nullable = false)
    private Long employerUserId;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    public Long getId() { return id; }
    public Job getJob() { return job; }
    public void setJob(Job job) { this.job = job; }
    public Long getWorkerUserId() { return workerUserId; }
    public void setWorkerUserId(Long workerUserId) { this.workerUserId = workerUserId; }
    public Long getEmployerUserId() { return employerUserId; }
    public void setEmployerUserId(Long employerUserId) { this.employerUserId = employerUserId; }
    public Instant getCreatedAt() { return createdAt; }
}