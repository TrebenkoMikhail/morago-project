package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.ThemeDto;
import com.habsida.moragoproject.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.dtos.UserDto;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.ThemeRepository;
import com.habsida.moragoproject.service.TranslatorProfileService;
import com.habsida.moragoproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class AdminController {

    private final UserService userService;
    private final TranslatorProfileService translatorProfileService;
    private final ThemeRepository themeRepository;

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> allUsers = userService.getAllUsers();
        return ResponseEntity.ok(allUsers);
    }

    @GetMapping("/translators")
    public ResponseEntity<List<TranslatorProfile>> getAllTranslators() {
        List<TranslatorProfile> translators = translatorProfileService.findAll();
        return ResponseEntity.ok(translators);
    }

    @GetMapping("/themes")
    public ResponseEntity<List<ThemeDto>> getAllThemes() {
        List<ThemeDto> themes = themeRepository.findAll()
                .stream()
                .map(theme -> new ThemeDto(theme.getId(), theme.getName()))
                .toList();
        return ResponseEntity.ok(themes);
    }

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody UserDto userDto) {
        userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("User created successfully");
    }

    @PostMapping("/translators")
    public ResponseEntity<TranslatorProfile> addTranslator(@RequestBody TranslatorProfile translatorProfile) {
        TranslatorProfile savedTranslator = translatorProfileService.save(translatorProfile);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTranslator);
    }

    @PostMapping("/themes")
    public ResponseEntity<ThemeDto> addTheme(@RequestBody ThemeDto themeDto) {
        Theme savedTheme = themeRepository.save(new Theme(themeDto.getName()));
        return ResponseEntity.status(HttpStatus.CREATED).body(new ThemeDto(savedTheme.getId(), savedTheme.getName()));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        userService.updateUser(id, updatedUser);
        return ResponseEntity.ok("User updated successfully");
    }


    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<Optional<User>> getUserBYPHone(@PathVariable String phone) {
        Optional<User> user = userService.getUserByPhone(phone);
        return ResponseEntity.ok(user);
    }
}
