package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Call;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CallRepository extends JpaRepository<Call, Long> {
    Optional<Call> findById(Long id);
}
