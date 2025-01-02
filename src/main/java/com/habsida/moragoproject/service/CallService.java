package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Call;
import com.habsida.moragoproject.models.entities.Rating;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.CallRepository;
import com.habsida.moragoproject.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CallService {
    private final CallRepository callRepository;
    private final UserService userService;
    private final ThemeService themeService;
    private final RatingRepository ratingRepository;
    private final RatingService ratingService;
    @Transactional
    public Long createCall(Long translator_id, Long theme_id){
        Call call = new Call();
        User caller = userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("You are not authorized"));
        User recipient = userService.getUserById(translator_id);
        Theme theme = themeService.getThemeById(theme_id);
        call.setCaller_id(caller);
        call.setRecipient_id(recipient);
        call.setTheme_id(theme);
        call.set_end_call(false);
        call.setUser_has_rated(false);
        callRepository.save(call);
        return call.getId();
    }
    @Transactional
    public void endCall(Long call_id, BigDecimal grade){
        Call call = callRepository.findById(call_id).orElseThrow(()-> new RuntimeException("Something wrong"));

        Rating rating = new Rating();
        rating.setGrade(grade);
        rating.setWhoUser(userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("You are not authorized")));
        rating.setToWhomUser(call.getRecipient_id());
        ratingRepository.save(rating);
        ratingRepository.flush();
        call.setUser_has_rated(true);
        ratingService.updateUserRating(call.getRecipient_id().getId());

        call.set_end_call(true);
        Duration duration = Duration.between(call.getCreated_at(), LocalDateTime.now());
        int durationMin = (int)duration.toMinutes();
        call.setDuration(durationMin);
        call.setSum(call.getTheme_id().getPrice().multiply(BigDecimal.valueOf(durationMin)));
        callRepository.save(call);
    }
}
