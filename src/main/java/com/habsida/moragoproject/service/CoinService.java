package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.CoinDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.models.entities.Coin;
import com.habsida.moragoproject.repository.CoinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CoinService {
    private final CoinRepository coinRepository;

    public BigDecimal getCourse(BigDecimal won) {
        Coin coin = getLastCourse();
        return won.multiply(coin.getCoin());
    }

    @Transactional(rollbackFor = Exception.class)
    public void createCoin(CoinDto coinDto) {
        Coin coin = new Coin();
        coin.setCoin(coinDto.getCoin());
        coin.setWon(coinDto.getWon());
        coinRepository.save(coin);
    }

    @Transactional(readOnly = true)
    public Optional<Coin> getCoinById(Long id) {
        return coinRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Coin> getAllCoins() {
        return coinRepository.findAll();
    }

    @Transactional(rollbackFor = Exception.class)
    public Coin updateCoinById(Long id, CoinDto coinDto) {
        Coin updatedCoin = coinRepository.findById(id).get();
        updatedCoin.setWon(coinDto.getWon());
        updatedCoin.setCoin(coinDto.getCoin());
        coinRepository.save(updatedCoin);
        return updatedCoin;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteCoin(Long id) {
        coinRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public PageDto<Coin> getAllCoin(Pageable pageable) {
        Page<Coin> coins = coinRepository.findAll(pageable);
        return new PageDto<>(coins);
    }

    @Transactional(readOnly = true)
    public Coin getLastCourse() {
        return coinRepository.findLastEntity();
    }

}
