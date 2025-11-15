package com.choufjob.service;

import com.choufjob.dto.report.ReportRequest;
import com.choufjob.dto.report.ReportResponse;

public interface ReportService {
    ReportResponse report(ReportRequest request);
}