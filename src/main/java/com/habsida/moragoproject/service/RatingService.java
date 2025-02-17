package com.habsida.moragoproject.service;

import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Rating;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.RatingRepository;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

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
    @Transactional
    public void createRating(BigDecimal grade, String recipientPhone) {
        User caller = userService.getCurrentUser().orElseThrow(()-> new UserNotFoundException("You are not authorized"));
        User recipient = userService.getUserByPhone(recipientPhone).orElseThrow(()-> new UserNotFoundException("Entity not found"));

        Rating rating = new Rating();
        rating.setGrade(grade);
        rating.setWhoUser(caller);
        rating.setToWhomUser(recipient);
        ratingRepository.save(rating);
        updateUserRating(caller.getId());
        updateUserRating(recipient.getId());
    }
    @Transactional
    public void deleteRating(Long id) {
        ratingRepository.deleteById(id);
    }

    public Optional<Rating> getRatingById(Long id) {
        return ratingRepository.findById(id);
    }

    public Optional<Rating> getRatingByUser(User user) {
        return ratingRepository.findByWhoUser(user);
    }

    public List<Rating> getAllRating() {
        return ratingRepository.findAll();
    }
}
