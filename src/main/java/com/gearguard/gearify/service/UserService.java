package com.gearguard.gearify.service;

import com.gearguard.gearify.dto.user.UserRequestDto;
import com.gearguard.gearify.dto.user.UserResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {
    List<UserResponseDto> getAllUsers();
    List<UserResponseDto> getAllUsersByCompany(long company_id);
    UserResponseDto getUserById(long id);
    UserResponseDto createUser(UserRequestDto userRequestDto);
}
