package com.dzworld.customerdeskapi.repository;

import com.dzworld.customerdeskapi.entity.DashboardUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DashboardUserRepository extends JpaRepository<DashboardUser, Integer> {

    // Check duplicate email
    boolean existsByEmail(String email);

    // Get user by email
    Optional<DashboardUser> findByEmail(String email);

    // Delete by email (optional shortcut)
    void deleteByEmail(String email);

}
