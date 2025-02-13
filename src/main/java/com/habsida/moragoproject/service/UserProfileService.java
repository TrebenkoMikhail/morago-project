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

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;


    public UserProfile save(UserProfileDto userProfileDto) {
        UserProfile userProfile = new UserProfile();
        userProfile.setIsFreeCallMade(userProfileDto.getIsFreeCallMade());
        return userProfileRepository.save(userProfile);
    }

    public void save(UserProfile userProfile){
        userProfileRepository.save(userProfile);
    }
    public Page<TranslatorProfile> getTranslators(FindTranslatorDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize()/*, Sort.by("rating").descending()*/);
        return userRepository.findTranslatorsByLanguageAndTheme(dto.getLanguage(), dto.getTheme(), pageable);
    }

    public void deleteUser(long id) {
        userProfileRepository.deleteById(id);
    }

    public UserProfile getUserById(long id) {
        return userProfileRepository.findById(id).orElseThrow(()-> new UserNotFoundException("There is no user"));
    }
    @Transactional(rollbackFor = RuntimeException.class)
    public UserProfile update(Long id, UserProfileDto dto) {
        UserProfile existingUser = userProfileRepository.findById(id).orElseThrow(()->new UserNotFoundException("User not found"));
        existingUser.setIsFreeCallMade(dto.getIsFreeCallMade());
        existingUser.setUser(dto.getUser());
        return userProfileRepository.save(existingUser);
    }
}
