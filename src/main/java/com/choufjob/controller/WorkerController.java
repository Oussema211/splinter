package com.choufjob.controller;

import com.choufjob.dto.worker.WorkerProfileRequest;
import com.choufjob.dto.worker.WorkerResponse;
import com.choufjob.service.WorkerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/worker")
public class WorkerController {

    private final WorkerService workerService;

    public WorkerController(WorkerService workerService) {
        this.workerService = workerService;
    }

    @GetMapping("/me")
    public ResponseEntity<WorkerResponse> me() {
        return ResponseEntity.ok(workerService.getProfile());
    }

    @PutMapping("/profile")
    public ResponseEntity<WorkerResponse> update(@RequestBody @Valid WorkerProfileRequest request) {
        return ResponseEntity.ok(workerService.updateProfile(request));
    }
}