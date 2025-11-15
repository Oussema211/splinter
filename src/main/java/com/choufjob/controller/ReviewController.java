package com.choufjob.controller;

import com.choufjob.dto.review.ReviewRequest;
import com.choufjob.dto.review.ReviewResponse;
import com.choufjob.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> add(@RequestBody @Valid ReviewRequest request) {
        return ResponseEntity.ok(reviewService.addReview(request));
    }
}