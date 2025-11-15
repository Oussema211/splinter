package com.choufjob.controller;

import com.choufjob.dto.job.JobCreateRequest;
import com.choufjob.dto.job.JobPageResponse;
import com.choufjob.dto.job.JobResponse;
import com.choufjob.service.JobService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<JobResponse> create(@RequestBody @Valid JobCreateRequest request) {
        return ResponseEntity.ok(jobService.createJob(request));
    }

    @GetMapping
    public ResponseEntity<JobPageResponse> list(@RequestParam(required = false) String city,
                                                @RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(jobService.listJobs(city, PageRequest.of(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJob(id));
    }
}