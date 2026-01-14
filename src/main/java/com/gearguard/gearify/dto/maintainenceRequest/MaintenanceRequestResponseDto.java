package com.gearguard.gearify.dto.maintainenceRequest;

import com.gearguard.gearify.Enumerators.RequestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceRequestResponseDto {

    private Long id;
    private String title;
    private String description;

    private RequestStatus status;
    private String priority;

    private Long equipmentId;
    private Long assignedTeamId;
    private Long createdBy;

    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;
}