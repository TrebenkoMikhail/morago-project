package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Rating;
import com.habsida.moragoproject.models.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    @Query("SELECT avg(r.grade) FROM Rating r WHERE r.toWhomUser.id = :userId")
    BigDecimal calculateAvgGrade(@Param("userId") Long userId);

    @Query("SELECT sum(r.grade) FROM Rating r WHERE r.toWhomUser.id = :userId")
    int calculateSumGrade(@Param("userId") Long userId);

    Optional<Rating> findByWhoUser(User whoUser);

    Page<Rating> findAll(Pageable pageable);
}
