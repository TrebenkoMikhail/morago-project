package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.*;
import com.habsida.moragoproject.repository.CallRepository;
import com.habsida.moragoproject.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CallService {
    private final CallRepository callRepository;
    private final UserService userService;
    private final ThemeService themeService;
    private final RatingRepository ratingRepository;
    private final RatingService ratingService;
    private final UserProfileService userProfileService;

    @Transactional
    public Long createCall(Long translatorId, Long themeId){
        Call call = new Call();
        User caller = userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("You are not authorized"));
        User recipient = userService.getUserById(translatorId);
        Theme theme = themeService.getThemeById(themeId);
        call.setCallerId(caller);
        call.setRecipientId(recipient);
        call.setThemeId(theme);
        call.setEndCall(false);
        call.setUserHasRated(false);
        callRepository.save(call);
        return call.getId();
    }
    @Transactional
    public void endCall(Long callId, BigDecimal grade){
        Call call = callRepository.findById(callId).orElseThrow(()-> new RuntimeException("Something wrong"));
        User user = call.getCallerId();
        Rating rating = new Rating();
        rating.setGrade(grade);
        rating.setWhoUser(userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("You are not authorized")));
        rating.setToWhomUser(call.getRecipientId());
        ratingRepository.save(rating);
        ratingRepository.flush();
        call.setUserHasRated(true);
        ratingService.updateUserRating(call.getRecipientId().getId());

        call.setEndCall(true);
        Duration duration = Duration.between(call.getCreatedAt(), LocalDateTime.now());
        int durationMin = (int)duration.toMinutes();
        call.setDuration(durationMin);
        BigDecimal sum = call.getThemeId().getPrice().multiply(BigDecimal.valueOf(durationMin));
        call.setSum(sum);
        BigDecimal balance = user.getBalance().subtract(sum);
        callRepository.save(call);

        if (user.getUserProfile().getIsFreeCallMade()){
            user.setBalance(balance);
            userService.save(user);
        } else {
            UserProfile userProfile = user.getUserProfile();
            userProfile.setIsFreeCallMade(true);
            userProfileService.save(userProfile);
        }
    }
    @Transactional
    public void deleteCall(Long id) {
        callRepository.deleteById(id);
    }
    public List<Call> getAllCall() {
        User user = userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("You are not authorized"));
        return callRepository.findCalls(user.getId());
    }

}
