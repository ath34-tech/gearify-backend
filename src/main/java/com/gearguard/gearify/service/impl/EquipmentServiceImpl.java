package com.gearguard.gearify.service.impl;

import com.gearguard.gearify.dto.equipment.EquipmentRequestDto;
import com.gearguard.gearify.dto.equipment.EquipmentResponseDto;
import com.gearguard.gearify.model.Company;
import com.gearguard.gearify.model.Equipment;
import com.gearguard.gearify.model.Team;
import com.gearguard.gearify.model.User;
import com.gearguard.gearify.repository.CompanyRepository;
import com.gearguard.gearify.repository.EquipmentRepository;
import com.gearguard.gearify.repository.TeamRepository;
import com.gearguard.gearify.service.EquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentRepository equipmentRepository;
    private final CompanyRepository companyRepository;
    private final TeamRepository teamRepository;

    // ================= CREATE =================

    @Override
    public EquipmentResponseDto createEquipment(EquipmentRequestDto dto) {

        User currentUser = getCurrentUser();

        // ❌ company users cannot create for other companies
        if (!isSuperAdmin(currentUser)
                && !dto.getCompanyId().equals(currentUser.getCompany().getId())) {
            throw new AccessDeniedException("Cannot create equipment for another company");
        }

        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        Team team = null;
        if (dto.getDefaultTeamId() != null) {
            team = teamRepository.findById(dto.getDefaultTeamId())
                    .orElseThrow(() -> new RuntimeException("Team not found"));
        }

        Equipment equipment = Equipment.builder()
                .name(dto.getName())
                .serialNumber(dto.getSerialNumber())
                .location(dto.getLocation())
                .purchaseDate(dto.getPurchaseDate())
                .installationDate(dto.getInstallationDate())
                .warrantyEndDate(dto.getWarrantyEndDate())
                .company(company)
                .defaultTeam(team)
                .build();

        return mapToDto(equipmentRepository.save(equipment));
    }

    // ================= READ ALL =================

    @Override
    public List<EquipmentResponseDto> getAllEquipments() {

        User currentUser = getCurrentUser();

        List<Equipment> equipments;

        if (isSuperAdmin(currentUser)) {
            // ✅ SUPER ADMIN → ALL companies
            equipments = equipmentRepository.findAll();
        } else {
            // ✅ COMPANY USERS → ONLY THEIR COMPANY
            equipments = equipmentRepository.findByCompanyId(
                    currentUser.getCompany().getId()
            );
        }

        return equipments.stream()
                .map(this::mapToDto)
                .toList();
    }

    // ================= READ BY ID =================

    @Override
    public EquipmentResponseDto getEquipmentById(Long id) {

        User currentUser = getCurrentUser();

        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        // ❌ prevent cross-company access
        if (!isSuperAdmin(currentUser)
                && !equipment.getCompany().getId().equals(currentUser.getCompany().getId())) {
            throw new AccessDeniedException("Access denied to this equipment");
        }

        return mapToDto(equipment);
    }

    // ================= HELPERS =================

    private EquipmentResponseDto mapToDto(Equipment equipment) {
        return new EquipmentResponseDto(
                equipment.getId(),
                equipment.getName(),
                equipment.getSerialNumber(),
                equipment.getLocation(),
                equipment.getCompany().getId(),
                equipment.getDefaultTeam() != null
                        ? equipment.getDefaultTeam().getId()
                        : null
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
