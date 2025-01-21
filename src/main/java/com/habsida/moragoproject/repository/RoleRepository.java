package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.enums.RoleTypes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleTypes name);
}
