package com.gearguard.gearify.controller;

import com.gearguard.gearify.dto.user.UserRequestDto;
import com.gearguard.gearify.dto.user.UserResponseDto;
import com.gearguard.gearify.service.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping
    public ResponseEntity<List<UserResponseDto>> GetAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMPANY_ADMIN')")
    @GetMapping("/{company_id}")
    public ResponseEntity<List<UserResponseDto>> getUserByCompanyId(@PathVariable long company_id){
        return ResponseEntity.ok(userService.getAllUsersByCompany(company_id));
    }
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/user/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable long id){
        return ResponseEntity.ok(userService.getUserById(id));
    }
    @PreAuthorize("hasAnyRole('SUPER_ADMIN')")
    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto userRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userRequestDto));
    }
}
