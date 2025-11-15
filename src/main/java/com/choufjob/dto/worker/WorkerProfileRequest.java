package com.choufjob.dto.worker;

import jakarta.validation.constraints.NotBlank;

public class WorkerProfileRequest {
    @NotBlank
    private String bio;
    private String skills;
    private String city;

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}