package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    @Query("SELECT avg(r.grade) FROM Rating r WHERE r.toWhomUser.id = :userId")
    BigDecimal calculateAvgGrade(@Param("userId") Long userId);

    @Query("SELECT sum(r.grade) FROM Rating r WHERE r.toWhomUser.id = :userId")
    int calculateSumGrade(@Param("userId") Long userId);
}
