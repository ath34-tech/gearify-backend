package com.gearguard.gearify.service;

import com.gearguard.gearify.dto.equipment.EquipmentRequestDto;
import com.gearguard.gearify.dto.equipment.EquipmentResponseDto;

import java.util.List;

public interface EquipmentService {

    EquipmentResponseDto createEquipment(EquipmentRequestDto dto);

    List<EquipmentResponseDto> getAllEquipments();

    EquipmentResponseDto getEquipmentById(Long id);
}