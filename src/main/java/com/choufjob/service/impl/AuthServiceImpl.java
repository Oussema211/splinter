package com.choufjob.service.impl;

import com.choufjob.dto.auth.AuthResponseDto;
import com.choufjob.dto.auth.LoginRequestDto;
import com.choufjob.dto.auth.RegisterRequestDto;
import com.choufjob.model.Employer;
import com.choufjob.model.Role;
import com.choufjob.model.User;
import com.choufjob.model.Worker;
import com.choufjob.repository.EmployerRepository;
import com.choufjob.repository.UserRepository;
import com.choufjob.repository.WorkerRepository;
import com.choufjob.service.AuthService;
import com.choufjob.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final WorkerRepository workerRepository;
    private final EmployerRepository employerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository,
                           WorkerRepository workerRepository,
                           EmployerRepository employerRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.workerRepository = workerRepository;
        this.employerRepository = employerRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    @Transactional
    public AuthResponseDto register(RegisterRequestDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Username already taken");
        }
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());
        user.setEnabled(true);
        userRepository.save(user);

        if (dto.getRole() == Role.ROLE_WORKER) {
            Worker worker = new Worker();
            worker.setUser(user);
            workerRepository.save(worker);
        } else if (dto.getRole() == Role.ROLE_EMPLOYER) {
            Employer employer = new Employer();
            employer.setUser(user);
            employer.setCompanyName(user.getUsername());
            employerRepository.save(employer);
        }

        String token = jwtUtil.generateToken(user.getEmail(), Map.of("role", user.getRole().name()));
        return new AuthResponseDto(token, user.getRole(), user.getUsername());
    }

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));
        User user = userRepository.findByEmail(dto.getEmail()).orElseThrow();
        String token = jwtUtil.generateToken(user.getEmail(), Map.of("role", user.getRole().name()));
        return new AuthResponseDto(token, user.getRole(), user.getUsername());
    }
}