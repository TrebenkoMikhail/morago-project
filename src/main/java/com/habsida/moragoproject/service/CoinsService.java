package com.habsida.moragoproject.service;

import com.habsida.moragoproject.repository.CoinsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CoinsService {
    private final CoinsRepository coinsRepository;
    public BigDecimal getCourse(BigDecimal won) {
        return won;
    }
}
