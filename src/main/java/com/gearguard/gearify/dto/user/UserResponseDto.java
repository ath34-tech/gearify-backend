package com.gearguard.gearify.dto.user;


import com.gearguard.gearify.model.Company;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
    private long id;
    private String name;
    private String email;
    private Long companyId;
}
