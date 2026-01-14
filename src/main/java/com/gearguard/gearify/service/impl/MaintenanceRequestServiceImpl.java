package com.gearguard.gearify.service.impl;

import com.gearguard.gearify.Enumerators.RequestStatus;
import com.gearguard.gearify.dto.maintainenceRequest.MaintenanceRequestRequestDto;
import com.gearguard.gearify.dto.maintainenceRequest.MaintenanceRequestResponseDto;
import com.gearguard.gearify.model.Equipment;
import com.gearguard.gearify.model.MaintenanceRequest;
import com.gearguard.gearify.model.User;
import com.gearguard.gearify.repository.EquipmentRepository;
import com.gearguard.gearify.repository.MaintainenceRequestRepository;
import com.gearguard.gearify.service.MaintenanceRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceRequestServiceImpl implements MaintenanceRequestService {

    private final MaintainenceRequestRepository requestRepository;
    private final EquipmentRepository equipmentRepository;

    // ================= CREATE =================

    @Override
    public MaintenanceRequestResponseDto createRequest(MaintenanceRequestRequestDto dto) {

        User currentUser = getCurrentUser();

        Equipment equipment = equipmentRepository.findById(dto.getEquipmentId())
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        // ❌ prevent creating request for other company equipment
        if (!isSuperAdmin(currentUser)
                && !equipment.getCompany().getId().equals(currentUser.getCompany().getId())) {
            throw new AccessDeniedException("Cannot create request for another company");
        }

        MaintenanceRequest request = MaintenanceRequest.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .priority(dto.getPriority())
                .equipment(equipment)
                .assignedTeam(equipment.getDefaultTeam())
                .company(equipment.getCompany())
                .createdBy(currentUser)
                .status(RequestStatus.OPEN)
                .createdAt(LocalDateTime.now())
                .build();

        return mapToDto(requestRepository.save(request));
    }

    // ================= READ ALL =================

    @Override
    public List<MaintenanceRequestResponseDto> getAllRequests() {

        User currentUser = getCurrentUser();

        List<MaintenanceRequest> requests;

        if (isSuperAdmin(currentUser)) {
            // ✅ SUPER ADMIN → ALL REQUESTS
            requests = requestRepository.findAll();
        } else {
            // ✅ COMPANY USERS → ONLY THEIR COMPANY
            requests = requestRepository.findByCompanyId(
                    currentUser.getCompany().getId()
            );
        }

        return requests.stream()
                .map(this::mapToDto)
                .toList();
    }

    // ================= UPDATE STATUS =================

    @Override
    public MaintenanceRequestResponseDto updateStatus(Long requestId, RequestStatus status) {

        User currentUser = getCurrentUser();

        MaintenanceRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // ❌ prevent cross-company updates
        if (!isSuperAdmin(currentUser)
                && !request.getCompany().getId().equals(currentUser.getCompany().getId())) {
            throw new AccessDeniedException("Access denied to this request");
        }

        request.setStatus(status);

        if (status == RequestStatus.RESOLVED) {
            request.setResolvedAt(LocalDateTime.now());
        }

        return mapToDto(requestRepository.save(request));
    }

    // ================= HELPERS =================

    private MaintenanceRequestResponseDto mapToDto(MaintenanceRequest request) {
        return new MaintenanceRequestResponseDto(
                request.getId(),
                request.getTitle(),
                request.getDescription(),
                request.getStatus(),
                request.getPriority().name(),
                request.getEquipment().getId(),
                request.getAssignedTeam() != null
                        ? request.getAssignedTeam().getId()
                        : null,
                request.getCreatedBy().getId(),
                request.getCreatedAt(),
                request.getResolvedAt()
        );
    }

    private User getCurrentUser() {
        return (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }

    private boolean isSuperAdmin(User user) {
        return user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("SUPER_ADMIN"));
    }
}
