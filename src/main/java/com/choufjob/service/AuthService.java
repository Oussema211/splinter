package com.choufjob.service;

import com.choufjob.dto.auth.AuthResponseDto;
import com.choufjob.dto.auth.LoginRequestDto;
import com.choufjob.dto.auth.RegisterRequestDto;

public interface AuthService {
    AuthResponseDto register(RegisterRequestDto dto);
    AuthResponseDto login(LoginRequestDto dto);
}