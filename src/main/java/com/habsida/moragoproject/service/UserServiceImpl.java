package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.UserDto;
import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User createUser(UserDto userDto) {
        User user = new User();
        user.setPhone(userDto.getPhone());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setBalance(userDto.getBalance());
        List<Role> roles = new ArrayList<>(userDto.getRoles());
        user.setRoles(roles);
        return userRepository.save(user);
    }
    @Override
    @Transactional
    public void save(User user){
        userRepository.save(user);
    }

    @Override
    @Transactional
    public User updateUser(Long id, User updateUser) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        if (updateUser.getFirstName() != null) {
            existingUser.setFirstName(updateUser.getFirstName());
        }
        if (updateUser.getLastName() != null) {
            existingUser.setLastName(updateUser.getLastName());
        }
        return userRepository.save(existingUser);
    }


    @Override
    @Transactional
    public Optional<User> getCurrentUser() {
        var phone = SecurityContextHolder.getContext().getAuthentication().getName();
        var user = userRepository.findByPhone(phone);
        return user;
    }
    @Override
    @Transactional
    public void deleteUser(Long id) {

        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
    }

    @Override
    @Transactional
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public Optional<User> getUserByPhone(String phone) {
        return userRepository.findByPhone(phone);
    }

}
