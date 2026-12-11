package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.dtos.FindTranslatorDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.dtos.UserProfileDto;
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

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = RuntimeException.class)
    public UserProfile save(UserProfileDto userProfileDto) {
        UserProfile userProfile = new UserProfile();
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        return userProfileRepository.save(userProfile);
    }

    @Transactional(rollbackFor = UserNotFoundException.class)
    public void deleteUser(long id) {
        userProfileRepository.deleteById(id);
    }

    public UserProfile update(Long id, UserProfileDto userProfileDto) {
        UserProfile userProfile = userProfileRepository.findById(id).orElseThrow(() -> new UserNotFoundException("There is no user"));
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        return userProfileRepository.save(userProfile);
    }

    public UserProfile getUserById(long id) {
        return userProfileRepository.findById(id).orElseThrow(() -> new UserNotFoundException("There is no user"));
    }

    public PageResponseDto<UserProfile> getAllUserProfiles(Pageable pageable) {
        Page<UserProfile> userProfiles = userProfileRepository.findAll(pageable);
        return new PageResponseDto<>(userProfiles);
    }

    public Page<TranslatorProfile> getTranslators(FindTranslatorDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize()/*, Sort.by("rating").descending()*/);
        return userRepository.findTranslatorsByLanguageAndTheme(dto.getLanguage(), dto.getTheme(), pageable);
    }

}
