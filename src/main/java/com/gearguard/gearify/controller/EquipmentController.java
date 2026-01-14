package com.gearguard.gearify.controller;

import com.gearguard.gearify.dto.equipment.EquipmentRequestDto;
import com.gearguard.gearify.dto.equipment.EquipmentResponseDto;
import com.gearguard.gearify.service.EquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipments")
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService equipmentService;

    @PostMapping
    @PreAuthorize("hasAuthority('EQUIPMENT_CREATE')")
    public ResponseEntity<EquipmentResponseDto> createEquipment(
            @RequestBody EquipmentRequestDto dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(equipmentService.createEquipment(dto));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('EQUIPMENT_READ')")
    public ResponseEntity<List<EquipmentResponseDto>> getAllEquipments() {
        return ResponseEntity.ok(equipmentService.getAllEquipments());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('EQUIPMENT_READ')")
    public ResponseEntity<EquipmentResponseDto> getEquipmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(equipmentService.getEquipmentById(id));
    }
}