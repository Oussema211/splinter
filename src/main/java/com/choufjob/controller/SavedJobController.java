package com.choufjob.controller;

import com.choufjob.dto.savedjob.SaveJobRequest;
import com.choufjob.dto.savedjob.SavedJobResponse;
import com.choufjob.service.SavedJobService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saved-jobs")
public class SavedJobController {

    private final SavedJobService savedJobService;

    public SavedJobController(SavedJobService savedJobService) {
        this.savedJobService = savedJobService;
    }

    @PostMapping
    public ResponseEntity<SavedJobResponse> save(@RequestBody @Valid SaveJobRequest request) {
        return ResponseEntity.ok(savedJobService.saveJob(request));
    }

    @GetMapping
    public ResponseEntity<List<SavedJobResponse>> list() {
        return ResponseEntity.ok(savedJobService.listSavedJobs());
    }
}