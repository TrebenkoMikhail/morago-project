package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.enums.ERole;
import com.habsida.moragoproject.repository.RoleRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RoleRepository roleRepository;

    @Test
    public void testUserRoleRelationship() {
        try {
            Optional<Role> adminRole = roleRepository.findByName(ERole.ROLE_ADMIN);
            assertNotNull(adminRole);
        } catch (EntityNotFoundException e) {
            e.printStackTrace();
        }


    }
}