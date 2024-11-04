package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.entities.User;
import com.habsida.moragoproject.entities.Role;
import com.habsida.moragoproject.repositories.RoleRepository;
import com.habsida.moragoproject.servce.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;
    private final RoleRepository roleRepository;

    @Autowired
    public AdminController(UserService userService, RoleRepository roleRepository) {
        this.userService = userService;
        this.roleRepository = roleRepository;
    }

    @GetMapping("/home")
    public ResponseEntity<AdminHomeResponse> getAdminHomePage(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        AdminHomeResponse response = new AdminHomeResponse();
        response.setUsername(user.getUsername());
        response.setRoles(user.getRoles().stream().map(Role::getName).collect(Collectors.toList()));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/allUsers")
    public ResponseEntity<List<UserData>> getAllUsers() {
        List<User> allUsers = userService.getAllUsers();
        List<UserData> userDataList = allUsers.stream()
                .map(u -> new UserData(u.getId(), u.getEmail(), u.getRoles().stream().map(Role::getName).collect(Collectors.toList())))
                .collect(Collectors.toList());

        return ResponseEntity.ok(userDataList);
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addUser(@RequestBody User user) {
        Set<Role> roles = user.getRoles().stream()
                .map(role -> roleRepository.findByName(role.getName()))
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        if (roles.size() != user.getRoles().size()) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("success", false));
        }

        user.setRoles(roles);
        userService.addUser(user);

        return ResponseEntity.ok(Collections.singletonMap("success", true));
    }

    @PostMapping("/edit/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        User existingUser = userService.getUserById(id);
        if (existingUser != null) {
            userService.updateUser(updatedUser);
            return ResponseEntity.ok(Collections.singletonMap("success", true));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("success", false));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            userService.deleteUserById(id);
            return ResponseEntity.ok("User successfully deleted!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDetailsResponse> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            UserDetailsResponse userDetails = new UserDetailsResponse();
            userDetails.setId(user.getId());
            userDetails.setEmail(user.getEmail());
            userDetails.setUsername(user.getUsername());
            userDetails.setRoles(user.getRoles().stream().map(Role::getName).collect(Collectors.toList()));
            return ResponseEntity.ok(userDetails);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    public static class AdminHomeResponse {
        private String username;
        private List<String> roles;

        // Getters and setters
        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public List<String> getRoles() {
            return roles;
        }

        public void setRoles(List<String> roles) {
            this.roles = roles;
        }
    }

    public static class UserData {
        private Long id;
        private String email;
        private List<String> roles;

        public UserData(Long id, String email, List<String> roles) {
            this.id = id;
            this.email = email;
            this.roles = roles;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public List<String> getRoles() {
            return roles;
        }

        public void setRoles(List<String> roles) {
            this.roles = roles;
        }
    }

    public static class UserDetailsResponse {
        private Long id;
        private String email;
        private String username;
        private List<String> roles;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public List<String> getRoles() {
            return roles;
        }

        public void setRoles(List<String> roles) {
            this.roles = roles;
        }
    }
}

