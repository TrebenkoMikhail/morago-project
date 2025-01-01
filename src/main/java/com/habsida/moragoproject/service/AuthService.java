package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.*;
import com.habsida.moragoproject.models.ApprovalNotification;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.models.enums.Notification;
import com.habsida.moragoproject.repository.RoleRepository;
import com.habsida.moragoproject.repository.UserRepository;
import com.habsida.moragoproject.utils.JwtTokenUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserDetailsService userDetailsService;
    private final JwtTokenUtils jwtTokenUtils;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final RoleRepository roleRepository;
    private final TranslatorProfileService translatorProfileService;
    private final UserRepository userRepository;
    private final UserProfileService userProfileService;
    private final ApprovalNotificationService approvalNotificationService;
    @Transactional
    public JwtResponse createAuthToken(JwtRequest authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getPhone(), authRequest.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getPhone());
        String token = jwtTokenUtils.generateToken(userDetails);

        return new JwtResponse(token);
    }
    @Transactional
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
        userDto.setFirstName(registrationUserDto.getFirstName());
        userDto.setLastName(registrationUserDto.getLastName());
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
        approvalNotificationService.addTask(new ApprovalNotification(Notification.PENDING, "New translator are registered", LocalDateTime.now()
        ));
    }
    @Transactional
    public void registerUser(RegistrationUserDto registrationUserDto) {
        if (!registrationUserDto.getPassword().equals(registrationUserDto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not natch");
        }
        if (userService.getUserByPhone(registrationUserDto.getPhone()).isPresent()) {
            throw new IllegalArgumentException ("Phone already exist");
        }

        UserDto userDto = getUserDto(registrationUserDto);
        userDto.setRoles(List.of(roleRepository.findByName("ROLE_USER")
                .orElseThrow(()-> new EntityNotFoundException("Role not found"))));

        User newUser = userService.createUser(userDto);

        UserProfileDto userProfileDto = new UserProfileDto();
        userProfileDto.setIsFreeCallMade(false);

        UserProfile userProfile= userProfileService.save(userProfileDto);
        userProfile.setUser(newUser);
        newUser.setUserProfile(userProfile);
        userRepository.save(newUser);
        approvalNotificationService.addTask(new ApprovalNotification(Notification.PENDING, "New user are registered", LocalDateTime.now()
        ));
    }
    public UserDto getUserDto (RegistrationUserDto registrationUserDto) {
        UserDto userDto = new UserDto();
        userDto.setPhone(registrationUserDto.getPhone());
        userDto.setPassword(registrationUserDto.getPassword());
        userDto.setFirstName(registrationUserDto.getFirstName());
        userDto.setLastName(registrationUserDto.getLastName());
        userDto.setBalance(BigDecimal.valueOf(0));
        return userDto;
    }
}
