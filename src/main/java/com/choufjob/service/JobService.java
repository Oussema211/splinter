package com.choufjob.service;

import com.choufjob.dto.job.JobCreateRequest;
import com.choufjob.dto.job.JobPageResponse;
import com.choufjob.dto.job.JobResponse;
import org.springframework.data.domain.Pageable;

public interface JobService {
    JobResponse createJob(JobCreateRequest request);
    JobPageResponse listJobs(String city, Pageable pageable);
    JobResponse getJob(Long id);
}