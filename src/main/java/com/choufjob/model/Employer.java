package com.choufjob.model;

import jakarta.persistence.*;

@Entity
@Table(name = "employers", indexes = {
        @Index(name = "idx_employers_user_id", columnList = "user_id", unique = true)
})
public class Employer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 120)
    private String companyName;

    @Column(length = 255)
    private String companyBio;

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getCompanyBio() { return companyBio; }
    public void setCompanyBio(String companyBio) { this.companyBio = companyBio; }
}