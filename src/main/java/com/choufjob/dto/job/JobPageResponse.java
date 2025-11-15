package com.choufjob.dto.job;

import java.util.List;

public class JobPageResponse {
    private List<JobResponse> jobs;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;

    public JobPageResponse() {}
    public JobPageResponse(List<JobResponse> jobs, int page, int size, long totalElements, int totalPages) {
        this.jobs = jobs;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
    }

    public List<JobResponse> getJobs() { return jobs; }
    public void setJobs(List<JobResponse> jobs) { this.jobs = jobs; }
    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    public long getTotalElements() { return totalElements; }
    public void setTotalElements(long totalElements) { this.totalElements = totalElements; }
    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }
}