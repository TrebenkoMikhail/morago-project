package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.FindTranslatorDto;
import com.habsida.moragoproject.dtos.UserProfileDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.repository.UserProfileRepository;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public UserProfile create(UserProfileDto userProfileDto) {
        UserProfile userProfile = new UserProfile();
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        return userProfileRepository.save(userProfile);
    }

    @Transactional(readOnly = true)
    public List<UserProfile> getAllUserProfiles() {
        return userProfileRepository.findAll();
    }

    @Transactional(rollbackFor = Exception.class)
    public UserProfile update(Long id, UserProfileDto userProfile) {
        UserProfile userProfileUpdated = userProfileRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("UserProfile is not found"));
        return saveOrUpdateProfile(userProfileUpdated, userProfile);
    }

    private UserProfile saveOrUpdateProfile(UserProfile profile, UserProfileDto dto) {
        profile.setUser(dto.getUser());
        return userProfileRepository.save(profile);
    }

    @Transactional(readOnly = true)
    public Page<TranslatorProfile> getTranslators(FindTranslatorDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize()/*, Sort.by("rating").descending()*/);
        return userRepository.findTranslatorsByLanguageAndTheme(dto.getLanguage(), dto.getTheme(), pageable);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(long id) {
        userProfileRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public UserProfile getUserById(long id) {
        return userProfileRepository.findById(id).orElseThrow(() -> new UserNotFoundException("There is no user"));
    }


}
