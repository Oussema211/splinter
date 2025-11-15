package com.choufjob.service.impl;

import com.choufjob.dto.savedjob.SaveJobRequest;
import com.choufjob.dto.savedjob.SavedJobResponse;
import com.choufjob.model.Job;
import com.choufjob.model.SavedJob;
import com.choufjob.model.User;
import com.choufjob.repository.JobRepository;
import com.choufjob.repository.SavedJobRepository;
import com.choufjob.repository.UserRepository;
import com.choufjob.service.SavedJobService;
import com.choufjob.util.SecurityUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SavedJobServiceImpl implements SavedJobService {

    private final SavedJobRepository savedJobRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public SavedJobServiceImpl(SavedJobRepository savedJobRepository, UserRepository userRepository, JobRepository jobRepository) {
        this.savedJobRepository = savedJobRepository;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    @Transactional
    public SavedJobResponse saveJob(SaveJobRequest request) {
        String email = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByEmail(email).orElseThrow();
        Job job = jobRepository.findById(request.getJobId()).orElseThrow();
        savedJobRepository.findByUserAndJob(user, job).ifPresent(s -> { throw new IllegalArgumentException("Job already saved"); });
        SavedJob savedJob = new SavedJob();
        savedJob.setUser(user);
        savedJob.setJob(job);
        SavedJob saved = savedJobRepository.save(savedJob);
        return new SavedJobResponse(saved.getId(), saved.getJob().getId());
    }

    @Override
    public List<SavedJobResponse> listSavedJobs() {
        String email = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByEmail(email).orElseThrow();
        return savedJobRepository.findAll().stream()
                .filter(s -> s.getUser().getId().equals(user.getId()))
                .map(s -> new SavedJobResponse(s.getId(), s.getJob().getId()))
                .collect(java.util.stream.Collectors.toList());
    }
}