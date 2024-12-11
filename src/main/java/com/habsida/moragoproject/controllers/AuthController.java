package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.JwtRequest;
import com.habsida.moragoproject.dtos.JwtResponse;
import com.habsida.moragoproject.dtos.RegistrationUserDto;
import com.habsida.moragoproject.dtos.RegistrationUserProfileDto;
import com.habsida.moragoproject.exceptions.AppError;
import com.habsida.moragoproject.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
            logger.error("Неверные учетные данные для пользователя: {}", authRequest.getPhone(), e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AppError(HttpStatus.UNAUTHORIZED.value(), "Неправильный логин или пароль"));
        } catch (Exception e) {
            logger.error("Ошибка при авторизации пользователя: {}", authRequest.getPhone(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AppError(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Произошла внутренняя ошибка"));
        }
    }
    @PostMapping("/registration-translator")
    public ResponseEntity<?> registerTranslator(@RequestBody RegistrationUserDto registrationUserDto) {
        try {
            authService.registerTranslator(registrationUserDto);
            return ResponseEntity.ok(new RegistrationUserDto());
        } catch (BadCredentialsException e) {
            logger.error("Ошибка регистрации для пользователя: {}", registrationUserDto.getPhone(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Произошла внутренняя ошибка");
        }

    }
    @PostMapping("/registration-user")
    public ResponseEntity<?> registerUser(@RequestBody RegistrationUserDto registrationUserDto) {
        try {
            authService.registerUser(registrationUserDto);
            return ResponseEntity.ok(new RegistrationUserDto());
        } catch (BadCredentialsException e) {
            logger.error("Ошибка регистрации для пользователя: {}", registrationUserDto.getPhone(), e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Произошла внутренняя ошибка");
        }
    }

}
