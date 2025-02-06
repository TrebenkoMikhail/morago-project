package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.dtos.UserDto;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.service.TranslatorProfileService;
import com.habsida.moragoproject.service.UserDetailsServiceImpl;
import com.habsida.moragoproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {
    private final UserService userService;
    private final UserDetailsServiceImpl userDetailsService;
    private final TranslatorProfileService translatorProfileService;


    @GetMapping("/home")
    public ResponseEntity<?> getAdminHomePage(Authentication authentication) {
        String username = authentication.getName();
        UserDetails user = userDetailsService.loadUserByUsername(username);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }
        return ResponseEntity.ok(user);
    }

    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> allUsers = userService.getAllUsers();
        return ResponseEntity.ok(allUsers);
    }
    @GetMapping("/allTranslators")
    public ResponseEntity<List<TranslatorProfile>> getAllTranslators() {
        List<TranslatorProfile> allTranslator = translatorProfileService.findAll();
        return ResponseEntity.ok(allTranslator);
    }

    @GetMapping("/createTranslator")
    public ResponseEntity<TranslatorProfile> createTranslator(TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile translatorProfile = translatorProfileService.save(translatorProfileDto);
        return ResponseEntity.ok(translatorProfile);
    }

    @PostMapping("/createUser")
    public ResponseEntity<?> createUser(@RequestBody UserDto user) {
        userService.createUser(user);

        return ResponseEntity.ok(Collections.singletonMap("success", true));
    }

    @PostMapping("/updateUser/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        User existingUser = userService.getUserById(id);
        if (existingUser != null) {
            userService.updateUser(id, updatedUser);
            return ResponseEntity.ok(Collections.singletonMap("success", true));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("success", false));
        }
    }
    @PostMapping("/updateTranslator/{id}")
    public ResponseEntity<?> updateTranslator(@PathVariable Long id, @RequestBody TranslatorProfileDto translatorProfile) {
        TranslatorProfile tr = translatorProfileService.update(id, translatorProfile);
        return ResponseEntity.ok(tr);
    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            userService.deleteUser(id);
            return ResponseEntity.ok("User successfully deleted!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }
    @DeleteMapping("/deleteTranslator/{id}")
    public ResponseEntity<String> deleteTranslator(@PathVariable Long id) {
        return ResponseEntity.ok(translatorProfileService.deleteById(id));
    }

    @GetMapping("/getUser/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }
    @GetMapping("/getTranslator/{id}")
    public ResponseEntity<Optional<TranslatorProfile>> getTranslatorById(@PathVariable Long id) {
        return ResponseEntity.ok(translatorProfileService.getTranslatorById(id));
    }
}
