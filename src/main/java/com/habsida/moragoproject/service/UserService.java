package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.dtos.UserDto;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(rollbackFor = RuntimeException.class)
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

    @Transactional(rollbackFor = RuntimeException.class)
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Transactional
    public Optional<User> getCurrentUser() {
        String phone = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByPhone(phone);
    }


    @Transactional
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
    }

    @Transactional
    public PageResponseDto<User> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return new PageResponseDto<>(users);
    }

    @Transactional
    public Optional<User> getUserByPhone(String phone) {
        return userRepository.findByPhone(phone);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public User createUser(UserDto userDto) {
        User user = new User();
        user.setFirstName(userDto.getLastName());
        user.setLastName(userDto.getLastName());
        user.setPhone(userDto.getPhone());
        user.setPassword(userDto.getPassword());
        return userRepository.save(user);
    }
}
