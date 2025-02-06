package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.enums.RoleTypes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Set<Role> findByName(RoleTypes name);
}
