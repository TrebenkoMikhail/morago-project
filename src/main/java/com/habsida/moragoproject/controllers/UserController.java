package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.entities.User;
import com.habsida.moragoproject.entities.Role;
import com.habsida.moragoproject.servce.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/home")
    public ResponseEntity<UserHomeResponse> getUserHomePage(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);

        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        UserHomeResponse response = new UserHomeResponse();
        response.setUsername(user.getUsername());
        response.setRoles(user.getRoles().stream().map(Role::getName).collect(Collectors.toList()));
        response.setUserData(generateUserData(user));

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    private UserData generateUserData(User user) {
        return new UserData(user.getId(), user.getEmail(), user.getRoles().stream()
                .map(Role::getName).collect(Collectors.toList()));
    }

    public static class UserHomeResponse {
        private String username;
        private List<String> roles;
        private UserData userData;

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

        public UserData getUserData() {
            return userData;
        }

        public void setUserData(UserData userData) {
            this.userData = userData;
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
}


