package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dto.AuthResponseDTO;
import com.habsida.moragoproject.dto.LoginRequestDTO;
import com.habsida.moragoproject.entities.Role;
import com.habsida.moragoproject.entities.User;
import com.habsida.moragoproject.repositories.RoleRepository;
import com.habsida.moragoproject.servce.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class RegisterController {
    private final UserService userService;
    private final ResourceLoader resourceLoader;
    private final AuthenticationManager authenticationManager;
    private static final Logger logger = LoggerFactory.getLogger(RegisterController.class);
    private final RoleRepository roleRepository;

    @Autowired
    public RegisterController(UserService userService, ResourceLoader resourceLoader, AuthenticationManager authenticationManager, RoleRepository roleRepository) {
        this.userService = userService;
        this.resourceLoader = resourceLoader;
        this.authenticationManager = authenticationManager;
        this.roleRepository = roleRepository;
    }

    @GetMapping("/login")
    public ResponseEntity<String> getLoginUser() {
        try {
            Resource resource = resourceLoader.getResource("classpath:templates/login.html");
            byte[] fileData = FileCopyUtils.copyToByteArray(resource.getInputStream());
            String loginFormHtml = new String(fileData, StandardCharsets.UTF_8);
            return new ResponseEntity<>(loginFormHtml, HttpStatus.OK);
        } catch (IOException e) {
            logger.error("Error loading login form: ", e);
            return new ResponseEntity<>("Error loading login form", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    private List<String> getRoles(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
    }

    @PostMapping("/api/auth/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);

            return ResponseEntity.ok(new AuthResponseDTO("Login successful", getRoles(authentication)));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponseDTO("Invalid credentials", null));
        }
    }

    @GetMapping("/register")
    public ResponseEntity<String> showRegisterForm() {
        try {
            List<Role> roles = roleRepository.findAll();

            Resource resource = resourceLoader.getResource("classpath:templates/register.html");
            byte[] fileData = FileCopyUtils.copyToByteArray(resource.getInputStream());
            String registerFormHtml = new String(fileData, StandardCharsets.UTF_8);
            StringBuilder rolesOptions = new StringBuilder();
            for (Role role : roles) {
                rolesOptions.append("<option value=\"").append(role.getName()).append("\">")
                        .append(role.getName()).append("</option>");
            }
            registerFormHtml = registerFormHtml.replace("${rolesOptions}", rolesOptions.toString());
            return new ResponseEntity<>(registerFormHtml, HttpStatus.OK);
        } catch (IOException e) {
            logger.error("Error loading register form: ", e);
            return new ResponseEntity<>("Error loading register form", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        try {
            logger.debug("Received user registration data: {}", user);
            userService.addUser(user);

            response.put("success", true);
            response.put("message", "User registered successfully.");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error registering user: ", e);
            response.put("success", false);
            response.put("message", "Error registering user.");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
