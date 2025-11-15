package com.choufjob.dto.dashboard;

public class DashboardStatsResponse {
    private long totalJobs;
    private long totalMatches;
    private long totalMessages;
    private long totalNotifications;

    public DashboardStatsResponse() {}
    public DashboardStatsResponse(long totalJobs, long totalMatches, long totalMessages, long totalNotifications) {
        this.totalJobs = totalJobs;
        this.totalMatches = totalMatches;
        this.totalMessages = totalMessages;
        this.totalNotifications = totalNotifications;
    }

    public long getTotalJobs() { return totalJobs; }
    public void setTotalJobs(long totalJobs) { this.totalJobs = totalJobs; }
    public long getTotalMatches() { return totalMatches; }
    public void setTotalMatches(long totalMatches) { this.totalMatches = totalMatches; }
    public long getTotalMessages() { return totalMessages; }
    public void setTotalMessages(long totalMessages) { this.totalMessages = totalMessages; }
    public long getTotalNotifications() { return totalNotifications; }
    public void setTotalNotifications(long totalNotifications) { this.totalNotifications = totalNotifications; }
}