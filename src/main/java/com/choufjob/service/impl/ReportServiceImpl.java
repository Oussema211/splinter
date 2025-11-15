package com.choufjob.service.impl;

import com.choufjob.dto.report.ReportRequest;
import com.choufjob.dto.report.ReportResponse;
import com.choufjob.model.Report;
import com.choufjob.model.User;
import com.choufjob.repository.ReportRepository;
import com.choufjob.repository.UserRepository;
import com.choufjob.service.ReportService;
import com.choufjob.util.SecurityUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;
    private final UserRepository userRepository;

    public ReportServiceImpl(ReportRepository reportRepository, UserRepository userRepository) {
        this.reportRepository = reportRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public ReportResponse report(ReportRequest request) {
        String email = SecurityUtil.getCurrentUsername();
        User reporter = userRepository.findByEmail(email).orElseThrow();
        Report report = new Report();
        report.setReporterUserId(reporter.getId());
        report.setTargetUserId(request.getTargetUserId());
        report.setTargetJobId(request.getTargetJobId());
        report.setType(request.getType());
        report.setContent(request.getContent());
        report.setStatus("OPEN");
        Report saved = reportRepository.save(report);
        return new ReportResponse(saved.getId(), saved.getReporterUserId(), saved.getTargetUserId(), saved.getTargetJobId(), saved.getType(), saved.getStatus(), saved.getContent(), saved.getCreatedAt());
    }
}