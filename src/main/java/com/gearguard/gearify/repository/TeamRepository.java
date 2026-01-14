package com.gearguard.gearify.repository;

import com.gearguard.gearify.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team,Long> {
    List<Team> findByCompanyId(long company_id);
}
