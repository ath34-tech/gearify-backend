package com.gearguard.gearify.dto.equipment;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EquipmentRequestDto {

    private String name;
    private String serialNumber;
    private String location;

    private LocalDate purchaseDate;
    private LocalDate installationDate;
    private LocalDate warrantyEndDate;

    private Long companyId;
    private Long defaultTeamId;
}
