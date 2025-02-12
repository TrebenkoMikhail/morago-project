package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.dtos.UserProfileDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.*;
import com.habsida.moragoproject.models.enums.ECallStatus;
import com.habsida.moragoproject.repository.CallRepository;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CallService {
    private final CallRepository callRepository;
    private final UserService userService;
    private final ThemeService themeService;
    private final UserProfileService userProfileService;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public Long createCall(String translatorPhone, String themeName) {
        Call call = new Call();
        User caller = userService.getCurrentUser().orElseThrow(() -> new UsernameNotFoundException("You are not authorized"));
        User recipient = userService.getUserByPhone(translatorPhone).orElseThrow(() -> new EntityNotFoundException("User not found"));
        Theme theme = themeService.getThemeByName(themeName);
        if (caller.getBalance().compareTo(theme.getPrice()) < 0) {
            throw new RuntimeException("Please, top up your balance");
        }
        call.setStatus(ECallStatus.RINGING);
        call.setCallerId(caller);
        call.setRecipientId(recipient);
        call.setThemeId(theme);
        call.setEndCall(false);
        call.setUserHasRated(false);
        callRepository.save(call);
        return call.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public void endCall(Long callId, int durationMin) {
        Call call = callRepository.findById(callId).orElseThrow(() -> new RuntimeException("Something wrong"));
        User user = call.getCallerId();
        call.setEndCall(true);
        call.setDuration(durationMin);
        call.setStatus(ECallStatus.ENDED);

        BigDecimal sum = call.getThemeId().getPrice().multiply(BigDecimal.valueOf(durationMin));
        BigDecimal commission = sum.subtract(sum.multiply(BigDecimal.valueOf(0.30)));
        call.setSum(sum.add(commission));
        call.setCommission(commission);

        BigDecimal balance = user.getBalance().subtract(sum.add(commission));
        callRepository.save(call);

        if (user.getUserProfile().getIsFreeCallMade()) {
            user.setBalance(balance);
            userRepository.save(user);
        } else {
            UserProfile userProfile = user.getUserProfile();
            userProfile.setIsFreeCallMade(true);
            UserProfileDto userProfileDto = mapUserProfileToDto(userProfile);

            userProfileService.create(userProfileDto);
        }
    }

    private UserProfileDto mapUserProfileToDto(UserProfile userProfile) {
        UserProfileDto dto = new UserProfileDto();
        dto.setIsFreeCallMade(userProfile.getIsFreeCallMade());
        return dto;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteCall(Long id) {
        callRepository.deleteById(id);
    }

    public PageDto<Call> getAllCall(Pageable pageable) {
        User user = userService.getCurrentUser().orElseThrow(() -> new UserNotFoundException("You are not authorized"));
        Page page = callRepository.findCalls(pageable, user.getId());
        return new PageDto<>(page);
    }
}
