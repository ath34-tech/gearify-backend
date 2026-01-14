package com.gearguard.gearify.service.impl;


import com.gearguard.gearify.dto.user.UserRequestDto;
import com.gearguard.gearify.dto.user.UserResponseDto;
import com.gearguard.gearify.model.Company;
import com.gearguard.gearify.model.User;
import com.gearguard.gearify.repository.CompanyRepository;
import com.gearguard.gearify.repository.UserRepository;
import com.gearguard.gearify.service.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> users=userRepository.findAll();
        return users.stream()
                .map( user -> modelMapper.map(user,UserResponseDto.class))
                .toList();
    }

    @Override
    public List<UserResponseDto> getAllUsersByCompany(long company_id) {
        List<User> users = userRepository.findByCompanyId(company_id);

        return users.stream()
                .map(user -> modelMapper.map(user, UserResponseDto.class))
                .toList();
    }

    @Override
    public UserResponseDto getUserById(long id) {
        User user=userRepository.findById(id).orElseThrow(()->new IllegalArgumentException("User not found"));
        return modelMapper.map(user,UserResponseDto.class);
    }

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {

        // 1. Fetch Company using companyId from DTO
        Company company = companyRepository.findById(userRequestDto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        // 2. Create User entity MANUALLY
        User user = new User();
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        // 🔴 THIS LINE IS MANDATORY
        user.setCompany(company);

        // 3. Save user
        User savedUser = userRepository.save(user);

        // 4. Build response DTO
        UserResponseDto response = new UserResponseDto();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setCompanyId(company.getId());

        return response;
    }

}
