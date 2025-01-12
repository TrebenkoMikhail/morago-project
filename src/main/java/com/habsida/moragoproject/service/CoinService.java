package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.CoinDto;
import com.habsida.moragoproject.models.entities.Coin;
import com.habsida.moragoproject.repository.CoinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CoinService {
    private final CoinRepository coinRepository;

    public BigDecimal getCourse(BigDecimal won) {
        Coin coin = getLastCourse();
        return won.multiply(coin.getCoin());
    }
    @Transactional
    public Coin setCourse(CoinDto coinDto) {
        Coin coin = new Coin();
        coin.setCoin(coinDto.getCoin());
        coin.setWon(coinDto.getWon());
        return coinRepository.save(coin);
    }
    @Transactional
    public void deleteCoin(Long id) {
        coinRepository.deleteById(id);
    }

    public List<Coin> getAllCoin(){
        return coinRepository.findAll();
    }

    public Coin getLastCourse(){
        return coinRepository.findLastEntity();
    }

}
