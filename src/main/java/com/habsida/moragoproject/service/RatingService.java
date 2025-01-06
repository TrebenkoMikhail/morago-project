package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.RatingRepository;
import com.habsida.moragoproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class RatingService {
    private final RatingRepository ratingRepository;
    private final UserService userService;
    private final UserRepository userRepository;
    @Transactional
    public void updateUserRating(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        User user = userService.getUserById(userId);
        BigDecimal avgGrade = ratingRepository.calculateAvgGrade(userId);
        int sumGrade = ratingRepository.calculateSumGrade(userId);
        user.setRating(avgGrade);
        user.setTotalRating(sumGrade);
        userRepository.save(user);
    }
}
