package com.habsida.moragoproject.servce;

import com.habsida.moragoproject.entities.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {
    List<User> getAllUsers();
    User getUserById(Long id);
    void addUser(User user);
    void updateUser(User user);
    void deleteUserById(Long id);
    UserDetails loadUserByUsername(String username);
    User findByUsername(String username);
}
