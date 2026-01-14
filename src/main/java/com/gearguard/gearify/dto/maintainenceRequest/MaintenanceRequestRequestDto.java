package com.gearguard.gearify.dto.maintainenceRequest;

import com.gearguard.gearify.Enumerators.RequestPriority;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceRequestRequestDto {

    private String title;
    private String description;

    private RequestPriority priority;

    private Long equipmentId;
}