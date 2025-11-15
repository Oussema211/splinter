package com.choufjob.model;

import jakarta.persistence.*;

@Entity
@Table(name = "workers", indexes = {
        @Index(name = "idx_workers_user_id", columnList = "user_id", unique = true)
})
public class Worker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(length = 255)
    private String bio;

    @Column(length = 255)
    private String skills;

    @Column(length = 100)
    private String city;

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}