package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.UserDto;
import com.habsida.moragoproject.models.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(UserDto userDto);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    User getUserById(Long id);
    List<User> getAllUsers();
    Optional<User> getUserByPhone(String phone);
    Optional<User> getCurrentUser();
    void save(User user);
}
