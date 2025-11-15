package com.choufjob.service.impl;

import com.choufjob.dto.worker.WorkerProfileRequest;
import com.choufjob.dto.worker.WorkerResponse;
import com.choufjob.model.User;
import com.choufjob.model.Worker;
import com.choufjob.repository.UserRepository;
import com.choufjob.repository.WorkerRepository;
import com.choufjob.service.WorkerService;
import com.choufjob.util.SecurityUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkerServiceImpl implements WorkerService {

    private final WorkerRepository workerRepository;
    private final UserRepository userRepository;

    public WorkerServiceImpl(WorkerRepository workerRepository, UserRepository userRepository) {
        this.workerRepository = workerRepository;
        this.userRepository = userRepository;
    }

    @Override
    public WorkerResponse getProfile() {
        Worker worker = getCurrentWorker();
        return toResponse(worker);
    }

    @Override
    @Transactional
    public WorkerResponse updateProfile(WorkerProfileRequest request) {
        Worker worker = getCurrentWorker();
        worker.setBio(request.getBio());
        worker.setSkills(request.getSkills());
        worker.setCity(request.getCity());
        return toResponse(worker);
    }

    private Worker getCurrentWorker() {
        String email = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByEmail(email).orElseThrow();
        return workerRepository.findByUser_Id(user.getId()).orElseThrow();
    }

    private WorkerResponse toResponse(Worker worker) {
        return new WorkerResponse(
                worker.getId(),
                worker.getUser().getEmail(),
                worker.getUser().getUsername(),
                worker.getBio(),
                worker.getSkills(),
                worker.getCity()
        );
    }
}