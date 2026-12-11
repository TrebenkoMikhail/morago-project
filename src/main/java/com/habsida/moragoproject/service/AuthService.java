package com.habsida.moragoproject.service;

import com.habsida.moragoproject.exceptions.RoleNotFoundException;
import com.habsida.moragoproject.models.dtos.JwtRequest;
import com.habsida.moragoproject.models.dtos.JwtResponse;
import com.habsida.moragoproject.models.dtos.RegistrationUserDto;
import com.habsida.moragoproject.models.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.exceptions.InvalidPasswordException;
import com.habsida.moragoproject.exceptions.UserAlreadyExistsException;
import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.models.enums.ERole;
import com.habsida.moragoproject.repository.RoleRepository;
import com.habsida.moragoproject.repository.UserProfileRepository;
import com.habsida.moragoproject.repository.UserRepository;
import com.habsida.moragoproject.utils.JwtTokenUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserDetailsService userDetailsService;
    private final JwtTokenUtils jwtTokenUtils;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final TranslatorProfileService translatorProfileService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserProfileRepository userProfileRepository;
    private final RoleRepository roleRepository;

    public JwtResponse createAuthToken(JwtRequest authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getPhone(), authRequest.getPassword())
        );
        UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getPhone());
        String token = jwtTokenUtils.generateToken(userDetails);
        return new JwtResponse(token);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public void registerTranslator(RegistrationUserDto registrationUserDto) {
        if (!registrationUserDto.getPassword().equals(registrationUserDto.getConfirmPassword())) {
            throw new InvalidPasswordException("Passwords does not match");
        }
        if (userService.getUserByPhone(registrationUserDto.getPhone()).isPresent()) {
            throw new UserAlreadyExistsException("Phone already exists");
        }

        Optional<Role> role = roleRepository.findByName(ERole.ROLE_TRANSLATOR);
        Role userRole = role.orElseThrow(() -> new RoleNotFoundException("Role not found"));
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);

        User newUser = createUser(registrationUserDto, roles);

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

    @Transactional(rollbackFor = RuntimeException.class)
    public void registerUser(RegistrationUserDto registrationUserDto) {
        if (!registrationUserDto.getPassword().equals(registrationUserDto.getConfirmPassword())) {
            throw new InvalidPasswordException("Passwords does not match");
        }
        if (userService.getUserByPhone(registrationUserDto.getPhone()).isPresent()) {
            throw new UserAlreadyExistsException("Phone already exists");
        }
        Optional<Role> role = roleRepository.findByName(ERole.ROLE_USER);
        Role userRole = role.orElseThrow(() -> new RoleNotFoundException("Role not found"));
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);

        User user = createUser(registrationUserDto, roles);
        UserProfile userProfile = new UserProfile();
        userProfile.setIsFreeCallMade(false);
        userProfile.setUser(user);
        userProfileRepository.save(userProfile);
        user.setUserProfile(userProfile);
        userRepository.save(user);
    }

    public User createUser(RegistrationUserDto userDto, Set<Role> roles) {
        User user = new User();
        user.setPhone(userDto.getPhone());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setBalance(BigDecimal.valueOf(0));
        user.setRoles(roles);
        return userRepository.save(user);
    }
}
