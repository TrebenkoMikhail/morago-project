package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Rating;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.RatingRepository;
import com.habsida.moragoproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RatingService {
    private final RatingRepository ratingRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = RuntimeException.class)
    public void updateUserRating(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        User user = userService.getUserById(userId);

        Object[] result = ratingRepository.calculateAvgAndSumGrade(userId);
        BigDecimal avgGrade = result[0] != null ? (BigDecimal) result[0] : BigDecimal.ZERO;
        int sumGrade = result[1] != null ? ((Number) result[1]).intValue() : 0;

        user.setRating(avgGrade);
        user.setTotalRating(sumGrade);
        userRepository.save(user);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public void createRating(BigDecimal grade, String ratedPhone) {
        User rater = userService.getCurrentUser().orElseThrow(() -> new UserNotFoundException("You are not authorized"));
        User rated = userService.getUserByPhone(ratedPhone).orElseThrow(() -> new UserNotFoundException("Entity not found"));

        Rating rating = new Rating();
        rating.setGrade(grade);
        rating.setWhoUser(rater);
        rating.setToWhomUser(rated);
        ratingRepository.save(rating);
        updateUserRating(rated.getId());
    }

    public void deleteRating(Long id) {
        ratingRepository.deleteById(id);
    }

    public Optional<Rating> getRatingById(Long id) {
        return ratingRepository.findById(id);
    }

    public Optional<Rating> getRatingByUser(User user) {
        return ratingRepository.findByWhoUser(user);
    }

    public PageResponseDto<Rating> getAllRating(Pageable pageable) {
        Page<Rating> ratings = ratingRepository.findAll(pageable);
        return new PageResponseDto<>(ratings);
    }
}
