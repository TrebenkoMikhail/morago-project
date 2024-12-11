package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.CoinsDto;
import com.habsida.moragoproject.models.entities.Coins;
import com.habsida.moragoproject.repository.CoinsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CoinsService {
    private final CoinsRepository coinsRepository;
    @Transactional
    public BigDecimal getCourse(BigDecimal won) {
        Coins coins = getLastCourse();
        return won.multiply(coins.getCoin());
    }
    @Transactional
    public Coins setCourse(CoinsDto coinsDto) {
        Coins coins = new Coins();
        coins.setCoin(coinsDto.getCoin());
        coins.setWon(coinsDto.getWon());
        return coinsRepository.save(coins);
    }
    @Transactional
    public Coins getLastCourse(){
        return coinsRepository.findLastEntity();
    }

}
