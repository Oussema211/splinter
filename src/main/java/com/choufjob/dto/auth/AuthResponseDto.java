package com.choufjob.dto.auth;

import com.choufjob.model.Role;

public class AuthResponseDto {
    private String token;
    private Role role;
    private String username;

    public AuthResponseDto() {}
    public AuthResponseDto(String token, Role role, String username) {
        this.token = token;
        this.role = role;
        this.username = username;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}