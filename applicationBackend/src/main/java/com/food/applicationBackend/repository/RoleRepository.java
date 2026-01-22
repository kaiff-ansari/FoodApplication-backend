package com.food.applicationBackend.repository;

import com.food.applicationBackend.models.AppRole;
import com.food.applicationBackend.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(AppRole appRole);
}
