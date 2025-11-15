package com.choufjob.service.impl;

import com.choufjob.dto.dashboard.DashboardStatsResponse;
import com.choufjob.repository.JobRepository;
import com.choufjob.repository.MatchRepository;
import com.choufjob.repository.MessageRepository;
import com.choufjob.repository.NotificationRepository;
import com.choufjob.service.DashboardService;
import org.springframework.stereotype.Service;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final JobRepository jobRepository;
    private final MatchRepository matchRepository;
    private final MessageRepository messageRepository;
    private final NotificationRepository notificationRepository;

    public DashboardServiceImpl(JobRepository jobRepository,
                                MatchRepository matchRepository,
                                MessageRepository messageRepository,
                                NotificationRepository notificationRepository) {
        this.jobRepository = jobRepository;
        this.matchRepository = matchRepository;
        this.messageRepository = messageRepository;
        this.notificationRepository = notificationRepository;
    }

    @Override
    public DashboardStatsResponse stats() {
        return new DashboardStatsResponse(
                jobRepository.count(),
                matchRepository.count(),
                messageRepository.count(),
                notificationRepository.count()
        );
    }
}