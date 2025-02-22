package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.CoinDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.models.entities.Coin;
import com.habsida.moragoproject.repository.CoinRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CoinService {
    private final CoinRepository coinRepository;

    public void createCoin(CoinDto coinDto) {
        Coin coin = new Coin();
        coin.setCoin(coinDto.getCoin());
        coin.setWon(coinDto.getWon());
        coinRepository.save(coin);
    }
    public void deleteCoin(Long id) {
        coinRepository.deleteById(id);
    }

    public Coin updateCoinById(Long id, CoinDto dto) {
        Coin existingCoin = coinRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Coin not found"));
        existingCoin.setCoin(dto.getCoin());
        existingCoin.setWon(dto.getWon());
        return coinRepository.save(existingCoin);
    }

    public PageDto<Coin> getAllCoins(Pageable pageable) {
        return coinRepository.findAll(pageable);
    }

    public Optional<Coin> getCoinById(Long id) {
        return coinRepository.findById(id);
    }

    public Coin getLastCourse(){
        return coinRepository.findLastEntity();
    }

}
