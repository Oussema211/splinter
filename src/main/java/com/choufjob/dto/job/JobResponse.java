package com.choufjob.dto.job;

public class JobResponse {
    private Long id;
    private String title;
    private String description;
    private String city;
    private Double salaryMin;
    private Double salaryMax;
    private boolean active;
    private String employerCompanyName;

    public JobResponse() {}
    public JobResponse(Long id, String title, String description, String city,
                        Double salaryMin, Double salaryMax, boolean active, String employerCompanyName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.city = city;
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
        this.active = active;
        this.employerCompanyName = employerCompanyName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Double getSalaryMin() { return salaryMin; }
    public void setSalaryMin(Double salaryMin) { this.salaryMin = salaryMin; }
    public Double getSalaryMax() { return salaryMax; }
    public void setSalaryMax(Double salaryMax) { this.salaryMax = salaryMax; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public String getEmployerCompanyName() { return employerCompanyName; }
    public void setEmployerCompanyName(String employerCompanyName) { this.employerCompanyName = employerCompanyName; }
}