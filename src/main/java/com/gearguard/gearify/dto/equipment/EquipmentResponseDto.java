package com.gearguard.gearify.dto.equipment;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EquipmentResponseDto {

    private Long id;
    private String name;
    private String serialNumber;
    private String location;

    private Long companyId;
    private Long defaultTeamId;
}