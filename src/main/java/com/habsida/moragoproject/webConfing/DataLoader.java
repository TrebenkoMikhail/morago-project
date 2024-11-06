//package com.habsida.moragoproject.webConfing;
//
//import com.habsida.moragoproject.entities.Role;
//import com.habsida.moragoproject.entities.User;
//import com.habsida.moragoproject.repositories.RoleRepository;
//import com.habsida.moragoproject.repositories.UserRepository;
//import com.habsida.moragoproject.servce.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.Set;
//
//@Component
//public class DataLoader implements CommandLineRunner{
//
//    private final RoleRepository roleRepository;
//    private final UserService userService;
//
//    @Autowired
//    public DataLoader(RoleRepository roleRepository, UserRepository userRepository, UserService userService) {
//        this.roleRepository = roleRepository;
//        this.userService = userService;
//    };
//
//    @Override
//    public void run(String... args) throws Exception {
//        userService.deleteUserById(1L);
//        userService.deleteUserById(2L);
//
//        Role adminRole = roleRepository.findByName("ROLE_ADMIN");
//        if (adminRole == null) {
//            adminRole = new Role("ROLE_ADMIN");
//            roleRepository.save(adminRole);
//        }
//        Role userRole = roleRepository.findByName("ROLE_USER");
//        if (userRole == null) {
//            userRole = new Role("ROLE_USER");
//            roleRepository.save(userRole);
//        }
//        if (userService.findByUsername("ad") == null) {
//            User adminUser = new User("ad@mail","ad", "ad", Set.of(adminRole));
//            userService.addUser(adminUser);
//        }
//        if (userService.findByUsername("as") == null) {
//           User userUser = new User("as@mail", "as", "as", Set.of(userRole));
//           userService.addUser(userUser);
//        }
//
////        if (roleRepository.findByName("ROLE_ADMIN") == null) {
////            roleRepository.save(new Role("ROLE_ADMIN"));
////            System.out.println("ROLE_ADMIN has been added to the database.");
////        }
////
////        if (roleRepository.findByName("ROLE_USER") == null) {
////            roleRepository.save(new Role("ROLE_USER"));
////            System.out.println("ROLE_USER has been added to the database.");
////        }
//    }
//}
