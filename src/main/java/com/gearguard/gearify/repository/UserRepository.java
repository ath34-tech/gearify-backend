package com.gearguard.gearify.repository;

import com.gearguard.gearify.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findByCompanyId(Long company_id);
    Optional<User> findByEmail(String email);
}
