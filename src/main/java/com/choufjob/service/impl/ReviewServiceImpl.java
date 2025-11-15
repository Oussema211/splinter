package com.choufjob.service.impl;

import com.choufjob.dto.review.ReviewRequest;
import com.choufjob.dto.review.ReviewResponse;
import com.choufjob.model.Review;
import com.choufjob.model.User;
import com.choufjob.repository.ReviewRepository;
import com.choufjob.repository.UserRepository;
import com.choufjob.service.ReviewService;
import com.choufjob.util.SecurityUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public ReviewResponse addReview(ReviewRequest request) {
        String email = SecurityUtil.getCurrentUsername();
        User reviewer = userRepository.findByEmail(email).orElseThrow();
        Review review = new Review();
        review.setReviewerUserId(reviewer.getId());
        review.setReviewedUserId(request.getReviewedUserId());
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        Review saved = reviewRepository.save(review);
        return new ReviewResponse(saved.getId(), saved.getReviewerUserId(), saved.getReviewedUserId(), saved.getRating(), saved.getComment(), saved.getCreatedAt());
    }
}