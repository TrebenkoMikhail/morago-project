package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.RegistrationUserDto;
import com.habsida.moragoproject.models.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(RegistrationUserDto registrationUserDto);
    User updateUser(Long id, User user);
    void deleteUser(long id);
    User getUserById(long id);
    List<User> getAllUsers();
    Optional<User> getUserByPhone(String phone);
}
