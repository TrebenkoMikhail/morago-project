package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.JwtRequest;
import com.habsida.moragoproject.dtos.RegistrationUserDto;
import com.habsida.moragoproject.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/auth")
    public ResponseEntity<?> createAuthToken(@RequestBody JwtRequest authRequest) {
        return authService.createAuthToken(authRequest);
    }

    @PostMapping("/registration-translator")
    public ResponseEntity<?> registerTranslator(@RequestBody RegistrationUserDto registrationUserDto) {
        return authService.registerTranslator(registrationUserDto);
    }
    @PostMapping("/registration-user")
    public ResponseEntity<?> registerUser(@RequestBody RegistrationUserDto registrationUserDto) {
        return authService.registerUser(registrationUserDto);
    }

}
