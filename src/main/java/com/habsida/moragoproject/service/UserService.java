package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User updateUser(User user);
    void deleteUser(long id);
    User getUserById(long id);
    List<User> getAllUsers();
}
