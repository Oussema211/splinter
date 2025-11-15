package com.choufjob.service;

import com.choufjob.dto.worker.WorkerProfileRequest;
import com.choufjob.dto.worker.WorkerResponse;

public interface WorkerService {
    WorkerResponse getProfile();
    WorkerResponse updateProfile(WorkerProfileRequest request);
}