package com.choufjob.service.impl;

import com.choufjob.dto.job.JobCreateRequest;
import com.choufjob.dto.job.JobPageResponse;
import com.choufjob.dto.job.JobResponse;
import com.choufjob.model.Employer;
import com.choufjob.model.Job;
import com.choufjob.model.User;
import com.choufjob.repository.EmployerRepository;
import com.choufjob.repository.JobRepository;
import com.choufjob.repository.UserRepository;
import com.choufjob.service.JobService;
import com.choufjob.util.SecurityUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final EmployerRepository employerRepository;
    private final UserRepository userRepository;

    public JobServiceImpl(JobRepository jobRepository,
                          EmployerRepository employerRepository,
                          UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.employerRepository = employerRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public JobResponse createJob(JobCreateRequest request) {
        String email = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByEmail(email).orElseThrow();
        Employer employer = employerRepository.findByUser_Id(user.getId()).orElseThrow(() -> new IllegalArgumentException("Employer profile not found"));
        Job job = new Job();
        job.setEmployer(employer);
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setCity(request.getCity());
        job.setSalaryMin(request.getSalaryMin());
        job.setSalaryMax(request.getSalaryMax());
        job.setActive(true);
        jobRepository.save(job);
        return toDto(job);
    }

    @Override
    public JobPageResponse listJobs(String city, Pageable pageable) {
        Page<Job> page = city == null || city.isBlank() ?
                jobRepository.findByActiveTrue(pageable) :
                jobRepository.findByActiveTrueAndCityIgnoreCase(city, pageable);
        return new JobPageResponse(
                page.map(this::toDto).getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    @Override
    public JobResponse getJob(Long id) {
        Job job = jobRepository.findById(id).orElseThrow();
        return toDto(job);
    }

    private JobResponse toDto(Job job) {
        return new JobResponse(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getCity(),
                job.getSalaryMin(),
                job.getSalaryMax(),
                job.isActive(),
                job.getEmployer() != null ? job.getEmployer().getCompanyName() : null
        );
    }
}