package com.gearguard.gearify.repository;

import com.gearguard.gearify.model.Permissions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permissions,Long> {
}
