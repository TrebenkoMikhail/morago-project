package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.UserProfileDto;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.models.enums.NotificationStatus;
import com.habsida.moragoproject.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;
    private final UserService userService;
    private final NotificationService notificationService;

    public UserProfile save(UserProfileDto userProfileDto) {
        UserProfile userProfile = new UserProfile();
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        notificationService.createNotification(NotificationStatus.PENDING, "User ID: " + userProfileDto.getUser().getId());
        return userProfileRepository.save(userProfile);
    }
    public UserProfile createUser(UserProfile userProfile) {
        UserProfile user = userProfileRepository.findById(userProfile.getId()).orElseThrow(() -> new RuntimeException("User is not found!"));
        return userProfileRepository.save(user);
    }


    public UserProfile updateUser(Long id, User user) {
        User existingUser = userService.updateUser(id, user);
        UserProfile existingUserProfile = userProfileRepository.findById(id).orElseThrow(() -> new RuntimeException("User is not found!"));
        existingUserProfile.setUpdatedAt(existingUser.getUpdatedAt());
        return userProfileRepository.save(existingUserProfile);
    }

    public void deleteUser(long id) {
        userProfileRepository.deleteById(id);
    }

    public UserProfile getUserById(long id) {
        return userProfileRepository.findById(id).orElseThrow(() -> new RuntimeException("User is not found!"));
    }
}
