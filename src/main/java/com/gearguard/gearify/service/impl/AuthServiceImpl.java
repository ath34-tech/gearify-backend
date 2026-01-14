package com.gearguard.gearify.service.impl;

import com.gearguard.gearify.dto.login.LoginRequestDto;
import com.gearguard.gearify.dto.login.LoginResponseDto;
import com.gearguard.gearify.model.User;
import com.gearguard.gearify.repository.UserRepository;
import com.gearguard.gearify.security.JwtUtil;
import com.gearguard.gearify.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(), loginRequestDto.getPassword())
        );
        User user= (User) authentication.getPrincipal();
        String token=jwtUtil.generateToken(user);
        return new LoginResponseDto(token);
    }
}
