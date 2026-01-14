package com.gearguard.gearify.controller;

import com.gearguard.gearify.dto.login.LoginRequestDto;
import com.gearguard.gearify.dto.login.LoginResponseDto;
import com.gearguard.gearify.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto dto){
        return authService.login(dto);
    }
}
