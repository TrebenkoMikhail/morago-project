package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.CoinDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.models.entities.Coin;
import com.habsida.moragoproject.repository.CoinRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CoinService {
    private final CoinRepository coinRepository;

    public BigDecimal getCourse(BigDecimal won) {
        Coin coin = getLastCourse();
        return won.multiply(coin.getCoin());
    }
    public Coin createCoin(CoinDto coinDto) {
        Coin coin = new Coin();
        coin.setCoin(coinDto.getCoin());
        coin.setWon(coinDto.getWon());
        return coinRepository.save(coin);
    }
    public void deleteCoin(Long id) {
        coinRepository.deleteById(id);
    }

    public PageDto<Coin> getAllCoin(Pageable pageable){
        Page<Coin> coins =  coinRepository.findAll(pageable);
        return new PageDto<>(coins);
    }

    public Coin getLastCourse(){
        return coinRepository.findLastEntity();
    }

    public Coin updateCoinById(Long id, CoinDto dto) {
        Coin existingCoin = coinRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Coin not found"));
        existingCoin.setCoin(dto.getCoin());
        existingCoin.setWon(dto.getWon());
        return coinRepository.save(existingCoin);
    }

    public PageDto<Coin> getAllCoins(Pageable pageable) {
        Page<Coin> coins = coinRepository.findAll(pageable);
        return new PageDto<>(coins);
    }

    public Optional<Coin> getCoinById(Long id) {
        return coinRepository.findById(id);
    }

}
