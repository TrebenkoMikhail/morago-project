package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.UserProfileDto;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.models.enums.NotificationType;
import com.habsida.moragoproject.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;
    private final UserService userService;
    private final ApprovalNotificationService notificationService;


    @Transactional
    public UserProfile save(UserProfileDto userProfileDto) {
        UserProfile userProfile = new UserProfile();
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        notificationService.createNotification(NotificationType.PENDING, "User ID: " + userProfileDto.getUser().getId());
        return userProfileRepository.save(userProfile);
    }
    public UserProfile createUser(UserProfile userProfile) {
        UserProfile user = userProfileRepository.findById(userProfile.getId()).get();
        return userProfileRepository.save(user);
    }


    public UserProfile updateUser(Long id, User user) {
        User existingUser = userService.updateUser(id, user);
        UserProfile existingUserProfile = userProfileRepository.findById(id).get();
        existingUserProfile.setUpdatedAt(existingUser.getUpdatedAt());
        return userProfileRepository.save(existingUserProfile);
    }

    public void deleteUser(long id) {
        userProfileRepository.deleteById(id);
    }

    public UserProfile getUserById(long id) {
        return userProfileRepository.findById(id).get();
    }
}
