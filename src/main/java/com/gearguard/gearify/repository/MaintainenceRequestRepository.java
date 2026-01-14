package com.gearguard.gearify.repository;

import com.gearguard.gearify.model.MaintenanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintainenceRequestRepository extends JpaRepository<MaintenanceRequest,Long> {
    List<MaintenanceRequest> findByCompanyId(long company_id);
}
