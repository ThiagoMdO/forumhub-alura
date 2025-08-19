package com.alura.ForumHub.repositories;

import com.alura.ForumHub.entities.Role;
import com.alura.ForumHub.enums.RolesUserEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {
    Optional<Role> findByTypeRole(RolesUserEnum name);
}
