package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.*;
import com.habsida.moragoproject.exceptions.AppError;
import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.RoleRepository;
import com.habsida.moragoproject.utils.JwtTokenUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserDetailsService userDetailsService;
    private final JwtTokenUtils jwtTokenUtils;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final RoleRepository roleRepository;
    private final TranslatorProfileService translatorProfileService;

    public ResponseEntity<?> createAuthToken(JwtRequest authRequest) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getPhone(), authRequest.getPassword()));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AppError(HttpStatus.UNAUTHORIZED.value(), "Неправильный логин или пароль"));
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getPhone());
        String token = jwtTokenUtils.generateToken(userDetails);
        return ResponseEntity.ok(new JwtResponse(token));
    }

    public ResponseEntity<?> registerTranslator(RegistrationUserDto registrationUserDto) {
        if (!registrationUserDto.getPassword().equals(registrationUserDto.getConfirmPassword())) {
            return ResponseEntity.badRequest()
                    .body(new AppError(HttpStatus.BAD_REQUEST.value(), "Passwords do not match"));
        }

        if (userService.getUserByPhone(registrationUserDto.getPhone()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(new AppError(HttpStatus.BAD_REQUEST.value(), "Phone already exists"));
        }

        Optional<Role> translatorRoleOptional = roleRepository.findByName("ROLE_TRANSLATOR");
        if (translatorRoleOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AppError(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Role 'ROLE_TRANSLATOR' not found"));
        }

        Role translatorRole = translatorRoleOptional.get();

        UserDto userDto = new UserDto();
        userDto.setPhone(registrationUserDto.getPhone());
        userDto.setPassword(registrationUserDto.getPassword());
        userDto.setRoles(List.of(translatorRole));

        User newUser = userService.createUser(userDto);

        TranslatorProfile translatorProfile = new TranslatorProfile();
        translatorProfile.setLevelOfKorean(registrationUserDto.getLevelOfKorean());
        translatorProfile.setLanguages(registrationUserDto.getLanguages());
        translatorProfile.setIsAvailable(false);
        translatorProfile.setIsOnline(false);
        translatorProfile.setCreatedAt(LocalDateTime.now());

        translatorProfile.setUser(newUser.getTranslatorProfiles().getUser());
        TranslatorProfile savedTranslatorProfile = translatorProfileService.save(translatorProfile);
        newUser.setTranslatorProfiles(savedTranslatorProfile);
        userService.updateUser(newUser.getId(), newUser);
        
        return ResponseEntity.ok(
                new RegistrationResponseDto(newUser.getId(), newUser.getPhone(), "Translator registered successfully")
        );
    }
}

