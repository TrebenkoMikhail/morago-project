package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.JwtRequest;
import com.habsida.moragoproject.models.dtos.JwtResponse;
import com.habsida.moragoproject.models.dtos.RegistrationUserDto;
import com.habsida.moragoproject.exceptions.AppError;
import com.habsida.moragoproject.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @PostMapping("/auth")
    public ResponseEntity<?> createAuthToken(@RequestBody JwtRequest authRequest) {
        try {
            JwtResponse jwtResponse = authService.createAuthToken(authRequest);
            return ResponseEntity.ok(jwtResponse);
        } catch (BadCredentialsException e) {
            logger.error("Invalid credentials for user: {}", authRequest.getPhone(), e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AppError(HttpStatus.UNAUTHORIZED.value(), "Incorrect login or password"));
        } catch (Exception e) {
            logger.error("Error during user authentication: {}", authRequest.getPhone(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AppError(HttpStatus.INTERNAL_SERVER_ERROR.value(), "An internal error occurred"));
        }
    }

    @PostMapping("/registration-translator")
    public ResponseEntity<?> registerTranslator(@RequestBody RegistrationUserDto registrationUserDto) {
        try {
            authService.registerTranslator(registrationUserDto);
            return ResponseEntity.ok(new RegistrationUserDto());
        } catch (BadCredentialsException e) {
            logger.error("Registration error for user: {}", registrationUserDto.getPhone(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An internal error occurred");
        }

    }

    @PostMapping("/registration-user")
    public ResponseEntity<?> registerUser(@RequestBody @Valid RegistrationUserDto registrationUserDto) {
        System.out.println("hello");
        try {

            authService.registerUser(registrationUserDto);
            return ResponseEntity.ok("Registration is successful");
        } catch (BadCredentialsException e) {
            logger.error("Registration error for user: {}", registrationUserDto.getPhone(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An internal error occurred");
        }
    }
}
