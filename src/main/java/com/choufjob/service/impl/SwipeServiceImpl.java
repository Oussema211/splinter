package com.choufjob.service.impl;

import com.choufjob.dto.match.MatchResponse;
import com.choufjob.dto.match.SwipeRequest;
import com.choufjob.model.Job;
import com.choufjob.model.Match;
import com.choufjob.model.User;
import com.choufjob.model.Worker;
import com.choufjob.repository.JobRepository;
import com.choufjob.repository.MatchRepository;
import com.choufjob.repository.UserRepository;
import com.choufjob.repository.WorkerRepository;
import com.choufjob.service.NotificationService;
import com.choufjob.service.SwipeService;
import com.choufjob.util.SecurityUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SwipeServiceImpl implements SwipeService {

    private final MatchRepository matchRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final WorkerRepository workerRepository;
    private final NotificationService notificationService;

    public SwipeServiceImpl(MatchRepository matchRepository,
                            JobRepository jobRepository,
                            UserRepository userRepository,
                            WorkerRepository workerRepository,
                            NotificationService notificationService) {
        this.matchRepository = matchRepository;
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
        this.workerRepository = workerRepository;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public MatchResponse swipe(SwipeRequest request) {
        String email = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByEmail(email).orElseThrow();
        Worker worker = workerRepository.findByUser_Id(user.getId()).orElseThrow();
        Job job = jobRepository.findById(request.getJobId()).orElseThrow();
        Match match = matchRepository.findByWorkerAndJob(worker, job)
                .orElseGet(() -> {
                    Match m = new Match();
                    m.setWorker(worker);
                    m.setJob(job);
                    return m;
                });
        match.setStatus(Boolean.TRUE.equals(request.getLike()) ? "LIKED" : "DISLIKED");
        matchRepository.save(match);

        if (Boolean.TRUE.equals(request.getLike())) {
            notificationService.notifyUser(job.getEmployer().getUser().getId(), "LIKE", user.getUsername() + " liked your job '" + job.getTitle() + "'.");
        }
        return new MatchResponse(job.getId(), match.getStatus());
    }
}