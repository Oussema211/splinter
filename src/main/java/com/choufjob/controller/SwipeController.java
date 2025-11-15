package com.choufjob.controller;

import com.choufjob.dto.match.MatchResponse;
import com.choufjob.dto.match.SwipeRequest;
import com.choufjob.service.SwipeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/swipe")
public class SwipeController {

    private final SwipeService swipeService;

    public SwipeController(SwipeService swipeService) {
        this.swipeService = swipeService;
    }

    @PostMapping
    public ResponseEntity<MatchResponse> swipe(@RequestBody @Valid SwipeRequest request) {
        return ResponseEntity.ok(swipeService.swipe(request));
    }
}