package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.dtos.UserDto;
import com.habsida.moragoproject.models.entities.User;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    User getUserById(Long id);
    PageDto<User> getAllUsers(Pageable pageable);
    Optional<User> getUserByPhone(String phone);
    Optional<User> getCurrentUser();

}
