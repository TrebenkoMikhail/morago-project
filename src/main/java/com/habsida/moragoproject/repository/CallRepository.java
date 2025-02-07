package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Call;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CallRepository extends JpaRepository<Call, Long> {
    Optional<Call> findById(Long id);
    @Query("SELECT e FROM Call e WHERE e.callerId.id = :userId")
    Page<Call> findCalls(Pageable pageable, @Param("userId") Long userId);
}
