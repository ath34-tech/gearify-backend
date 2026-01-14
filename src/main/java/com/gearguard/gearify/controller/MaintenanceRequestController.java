package com.gearguard.gearify.controller;

import com.gearguard.gearify.Enumerators.RequestStatus;
import com.gearguard.gearify.dto.maintainenceRequest.MaintenanceRequestRequestDto;
import com.gearguard.gearify.dto.maintainenceRequest.MaintenanceRequestResponseDto;
import com.gearguard.gearify.service.MaintenanceRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requests")
@RequiredArgsConstructor
public class MaintenanceRequestController {

    private final MaintenanceRequestService requestService;

    @PostMapping
    @PreAuthorize("hasAuthority('REQUEST_CREATE')")
    public ResponseEntity<MaintenanceRequestResponseDto> createRequest(
            @RequestBody MaintenanceRequestRequestDto dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(requestService.createRequest(dto));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('REQUEST_READ')")
    public ResponseEntity<List<MaintenanceRequestResponseDto>> getAllRequests() {
        return ResponseEntity.ok(requestService.getAllRequests());
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('REQUEST_UPDATE')")
    public ResponseEntity<MaintenanceRequestResponseDto> updateStatus(
            @PathVariable Long id,
            @RequestParam RequestStatus status) {

        return ResponseEntity.ok(
                requestService.updateStatus(id, status)
        );
    }
}
