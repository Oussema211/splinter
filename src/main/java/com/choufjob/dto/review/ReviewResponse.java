package com.choufjob.dto.review;

import java.time.Instant;

public class ReviewResponse {
    private Long id;
    private Long reviewerUserId;
    private Long reviewedUserId;
    private int rating;
    private String comment;
    private Instant createdAt;

    public ReviewResponse() {}
    public ReviewResponse(Long id, Long reviewerUserId, Long reviewedUserId, int rating, String comment, Instant createdAt) {
        this.id = id;
        this.reviewerUserId = reviewerUserId;
        this.reviewedUserId = reviewedUserId;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getReviewerUserId() { return reviewerUserId; }
    public void setReviewerUserId(Long reviewerUserId) { this.reviewerUserId = reviewerUserId; }
    public Long getReviewedUserId() { return reviewedUserId; }
    public void setReviewedUserId(Long reviewedUserId) { this.reviewedUserId = reviewedUserId; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}