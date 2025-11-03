package com.springframework.sfg_brewery.services;

import com.springframework.sfg_brewery.model.BeerDTO;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BeerServiceImpl implements BeerService {
    @Override
    public BeerDTO getBeerById(UUID beerId) {
        return BeerDTO.builder().id(UUID.randomUUID())
                .beerName("Kingfisher")
                .beerType("Strong")
                .build();
    }
    @Override
    public BeerDTO saveNewBeer(BeerDTO beerDTO){
        return BeerDTO.builder().id(UUID.randomUUID())
                .build();
    }
}
