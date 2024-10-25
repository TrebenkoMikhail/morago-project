package com.habsida.moragoproject.webConfing;

import com.habsida.moragoproject.entities.Role;
import com.habsida.moragoproject.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner{

    private final RoleRepository roleRepository;

    @Autowired
    public DataLoader(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    };

    @Override
    public void run(String... args) throws Exception {


        if (roleRepository.findByName("ROLE_ADMIN") == null) {
            roleRepository.save(new Role("ROLE_ADMIN"));
            System.out.println("ROLE_ADMIN has been added to the database.");
        }

        if (roleRepository.findByName("ROLE_USER") == null) {
            roleRepository.save(new Role("ROLE_USER"));
            System.out.println("ROLE_USER has been added to the database.");
        }
    }
}
