package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.dtos.UserDto;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.service.TranslatorProfileService;
import com.habsida.moragoproject.service.UserDetailsServiceImpl;
import com.habsida.moragoproject.service.UserProfileService;
import com.habsida.moragoproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final UserService userService;
    private final UserDetailsServiceImpl userDetailsService;
    private final TranslatorProfileService translatorProfileService;
    private final UserProfileService userProfileService;

    @Autowired
    public AdminController(UserService userService, UserDetailsServiceImpl userDetailsService, TranslatorProfileService translatorProfileService, UserProfileService userProfileService) {
        this.userService = userService;
        this.userDetailsService = userDetailsService;
        this.translatorProfileService = translatorProfileService;
        this.userProfileService = userProfileService;
    }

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

    @PostMapping("/createUser")
    public ResponseEntity<?> createUser(@RequestBody UserDto user) {
        userService.createUser(user);
        return ResponseEntity.ok(Collections.singletonMap("success", true));
    }

    @PostMapping("/editUser/{id}")
    public ResponseEntity<?> updateUser(@RequestBody User updatedUser, @PathVariable Long id) {
        User existingUser = userService.getUserById(id);
        if (existingUser != null) {
            userService.updateUser(id, updatedUser);
            return ResponseEntity.ok(Collections.singletonMap("success", true));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("success", false));
        }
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

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }
    @GetMapping("/getUserByPhone/{phone}")
    public ResponseEntity<?> getUserByPhone(@PathVariable String phone) {
        Optional<User> user = userService.getUserByPhone(phone);
        if (user.isPresent()) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
    }
    @GetMapping("/allTranslators")
    public ResponseEntity<List<TranslatorProfile>> getAllTranslators() {
        List<TranslatorProfile> allTranslator = translatorProfileService.findAll();
        return ResponseEntity.ok(allTranslator);
    }
    @PostMapping("/addTranslator")
    public ResponseEntity<?> addTranslator(@RequestBody TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile translatorProfile = translatorProfileService.save(translatorProfileDto);
        return ResponseEntity.ok(translatorProfile);
    }

    @PostMapping("/updateTranslator/{id}")
    public ResponseEntity<TranslatorProfile> updateTranslator(@RequestBody TranslatorProfileDto translatorProfileDto, @PathVariable Long id) {
        TranslatorProfile translatorProfile = translatorProfileService.update(id, translatorProfileDto);
        return ResponseEntity.ok(translatorProfile);
    }
    @DeleteMapping("/deleteTranslator/{id}")
    public ResponseEntity<String> deleteTranslator(@PathVariable Long id) {
        translatorProfileService.deleteById(id);
        return ResponseEntity.ok("The translator successfully deleted" );
    }
    @GetMapping("/getTranslator/{id}")
    public ResponseEntity<?> getTranslatorById(@PathVariable Long id) {
        return ResponseEntity.ok(translatorProfileService.getTranslatorById(id));
    }
    @PostMapping("/createUserProfile")
    public ResponseEntity<UserProfile> createUserProfile(@RequestBody UserProfile userProfile) {
        return ResponseEntity.ok(userProfileService.createUser(userProfile));
    }
    @PostMapping("/updateUserProfile/{id}")
    public ResponseEntity<?> updateUserProfile(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(userProfileService.updateUser(id, user));
    }
    @GetMapping("/getUserProfileById/{id}")
    public ResponseEntity<?> getUserProfile(@PathVariable Long id) {
        return ResponseEntity.ok(userProfileService.getUserById(id));
    }
    @DeleteMapping("/deleteUserProfileById/{id}")
    public ResponseEntity<?> deleteUserProfile(@PathVariable Long id) {
        userProfileService.deleteUser(id);
        return ResponseEntity.ok("The UserProfile has been deleted");
    }
}
