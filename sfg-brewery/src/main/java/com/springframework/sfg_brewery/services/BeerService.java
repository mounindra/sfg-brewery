package com.springframework.sfg_brewery.services;

import com.springframework.sfg_brewery.model.BeerDTO;

import java.util.UUID;

public interface BeerService {
    BeerDTO getBeerById(UUID beerId);

    BeerDTO saveNewBeer(BeerDTO beerDTO);
}
