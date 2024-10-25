package com.habsida.moragoproject.repositories;

import com.habsida.moragoproject.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}
