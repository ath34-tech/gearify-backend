package com.gearguard.gearify.service;

import com.gearguard.gearify.dto.login.LoginRequestDto;
import com.gearguard.gearify.dto.login.LoginResponseDto;

public interface AuthService {
    public LoginResponseDto login(LoginRequestDto loginRequestDto);
}
