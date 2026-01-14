package com.gearguard.gearify.service;

import com.gearguard.gearify.Enumerators.RequestStatus;
import com.gearguard.gearify.dto.maintainenceRequest.MaintenanceRequestRequestDto;
import com.gearguard.gearify.dto.maintainenceRequest.MaintenanceRequestResponseDto;

import java.util.List;

public interface MaintenanceRequestService {

    MaintenanceRequestResponseDto createRequest(MaintenanceRequestRequestDto dto);

    List<MaintenanceRequestResponseDto> getAllRequests();

    MaintenanceRequestResponseDto updateStatus(Long requestId, RequestStatus status);
}
