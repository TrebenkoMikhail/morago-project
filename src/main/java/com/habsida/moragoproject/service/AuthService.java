package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.*;
import com.habsida.moragoproject.exceptions.AppError;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.repository.RoleRepository;
import com.habsida.moragoproject.repository.TranslatorProfileRepository;
import com.habsida.moragoproject.repository.UserRepository;
import com.habsida.moragoproject.utils.JwtTokenUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserDetailsService userDetailsService;
    private final JwtTokenUtils jwtTokenUtils;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final RoleRepository roleRepository;
    private final TranslatorProfileRepository translatorProfileRepository;
    private final TranslatorProfileService translatorProfileService;
    private final UserRepository userRepository;
    private final UserProfileService userProfileService;
    private final PasswordEncoder passwordEncoder;

    public JwtResponse createAuthToken(JwtRequest authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getPhone(), authRequest.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getPhone());
        String token = jwtTokenUtils.generateToken(userDetails);

        return new JwtResponse(token); // Просто возвращаем DTO с токеном.
    }

    public void registerTranslator(RegistrationUserDto registrationUserDto) {
        if (!registrationUserDto.getPassword().equals(registrationUserDto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not natch");
        }
        if (userService.getUserByPhone(registrationUserDto.getPhone()).isPresent()) {
            throw new IllegalArgumentException ("Phone already exist");
        }

        UserDto userDto = new UserDto();
        userDto.setPhone(registrationUserDto.getPhone());
        userDto.setPassword(registrationUserDto.getPassword());
        userDto.setFirstName(registrationUserDto.getFirstname());
        userDto.setLastName(registrationUserDto.getLastname());
        userDto.setRoles(List.of(roleRepository.findByName("ROLE_TRANSLATOR").get()));
        User newUser = userService.createUser(userDto);

        TranslatorProfileDto translatorProfileDto = new TranslatorProfileDto();
        translatorProfileDto.setDateOfBirth(registrationUserDto.getDateOfBirth());
        translatorProfileDto.setEmail(registrationUserDto.getEmail());
        translatorProfileDto.setLevelOfKorean(registrationUserDto.getLevelOfKorean());
        translatorProfileDto.setThemes(registrationUserDto.getThemes());
        translatorProfileDto.setLanguages(registrationUserDto.getLanguages());

        TranslatorProfile translatorProfile = translatorProfileService.save(translatorProfileDto);
        translatorProfile.setUser(newUser);
        newUser.setTranslatorProfiles(translatorProfile);
        userRepository.save(newUser);
    }
    public ResponseEntity<?> registerUser(RegistrationUserDto registrationUserDto) {
        if (!registrationUserDto.getPassword().equals(registrationUserDto.getConfirmPassword())) {
            return new ResponseEntity<>(new AppError(HttpStatus.BAD_REQUEST.value(), "Passwords do not match"), HttpStatus.BAD_REQUEST);
        }
        if (userService.getUserByPhone(registrationUserDto.getPhone()).isPresent()) {
            return new ResponseEntity<>(new AppError(HttpStatus.BAD_REQUEST.value(), "Phone already exists"), HttpStatus.BAD_REQUEST);
        }

        UserDto userDto = new UserDto();
        userDto.setPhone(registrationUserDto.getPhone());
        userDto.setPassword(registrationUserDto.getPassword());
        userDto.setRoles(List.of(roleRepository.findByName("ROLE_USER").get()));

        User newUser = userService.createUser(userDto);

        UserProfile userProfile= new UserProfile();
        userProfile.setIsFreeCallMade(false);
        userProfile.setUser(newUser);
        userProfileService.save(userProfile);
        newUser.setUserProfileId(userProfile.getId());
        userRepository.save(newUser);
        userProfileService.save(userProfile);
        return ResponseEntity.ok(new RegistrationUserDto(userDto.getPhone(), userDto.getPassword(), userDto.getPassword()));
    }
}
