package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.FindTranslatorDto;
import com.habsida.moragoproject.dtos.UserProfileDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.repository.UserProfileRepository;
import com.habsida.moragoproject.repository.UserRepository;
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

    public UserProfile getUserById(long id) {
        return userProfileRepository.findById(id).orElseThrow(() -> new UserNotFoundException("There is no user"));
    }

    public List<UserProfile> getAllUserProfiles() {
        return userProfileRepository.findAll();
    }

    public Page<TranslatorProfile> getTranslators(FindTranslatorDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize()/*, Sort.by("rating").descending()*/);
        return userRepository.findTranslatorsByLanguageAndTheme(dto.getLanguage(), dto.getTheme(), pageable);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public UserProfile save(UserProfileDto userProfileDto) {
        UserProfile userProfile = new UserProfile();
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        return userProfileRepository.save(userProfile);
    }

    public UserProfile update(Long id, UserProfileDto userProfileDto) {
        UserProfile userProfile = userProfileRepository.findById(id).orElseThrow(() -> new UserNotFoundException("There is no user"));
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        return userProfileRepository.save(userProfile);
    }

    @Transactional(rollbackFor = UserNotFoundException.class)
    public void deleteUser(long id) {
        userProfileRepository.deleteById(id);
    }

}
