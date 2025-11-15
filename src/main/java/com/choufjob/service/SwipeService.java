package com.choufjob.service;

import com.choufjob.dto.match.MatchResponse;
import com.choufjob.dto.match.SwipeRequest;

public interface SwipeService {
    MatchResponse swipe(SwipeRequest request);
}