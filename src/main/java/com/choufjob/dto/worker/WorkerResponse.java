package com.choufjob.dto.worker;

public class WorkerResponse {
    private Long id;
    private String email;
    private String username;
    private String bio;
    private String skills;
    private String city;

    public WorkerResponse() {}
    public WorkerResponse(Long id, String email, String username, String bio, String skills, String city) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.bio = bio;
        this.skills = skills;
        this.city = city;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}