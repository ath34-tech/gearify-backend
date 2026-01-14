package com.gearguard.gearify.dto.team;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeamResponseDto {

    private Long id;
    private String name;
    private Long companyId;
}