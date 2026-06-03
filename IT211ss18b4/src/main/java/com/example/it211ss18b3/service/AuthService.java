package com.example.it211ss18b3.service;

import com.example.it211ss18b2.dto.*;
import com.example.it211ss18b2.entity.User;
import com.example.it211ss18b2.repository.UserRepository;
import com.example.it211ss18b2.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role("ROLE_USER")
                .build();

        userRepository.save(user);

        return "Register Success";
    }

    public com.example.it211ss18b2.dto.AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String accessToken =
                jwtService.generateToken(request.getEmail());

        String refreshToken =
                jwtService.generateToken(request.getEmail());

        return new com.example.it211ss18b2.dto.AuthResponse(
                accessToken,
                refreshToken
        );
    }
}