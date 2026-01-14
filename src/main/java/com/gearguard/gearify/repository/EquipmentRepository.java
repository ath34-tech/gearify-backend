package com.gearguard.gearify.repository;

import com.gearguard.gearify.model.Company;
import com.gearguard.gearify.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment,Long> {
    List<Equipment> findByCompanyId(long company_id);
}
