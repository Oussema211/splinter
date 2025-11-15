package com.choufjob.service;

import com.choufjob.dto.review.ReviewRequest;
import com.choufjob.dto.review.ReviewResponse;

public interface ReviewService {
    ReviewResponse addReview(ReviewRequest request);
}