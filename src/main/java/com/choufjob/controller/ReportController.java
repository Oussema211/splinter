package com.choufjob.controller;

import com.choufjob.dto.report.ReportRequest;
import com.choufjob.dto.report.ReportResponse;
import com.choufjob.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping
    public ResponseEntity<ReportResponse> create(@RequestBody @Valid ReportRequest request) {
        return ResponseEntity.ok(reportService.report(request));
    }
}