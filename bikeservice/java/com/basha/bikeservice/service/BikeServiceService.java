package com.basha.bikeservice.service;

import java.util.List;
import java.util.Optional;

import com.basha.bikeservice.model.BikeService;

public interface BikeServiceService {

    BikeService saveBike(BikeService bikeService);

    List<BikeService> getAllBikes();

    Optional<BikeService> getBikeById(int id);

    BikeService updateBike(int id, BikeService bikeService);

    void deleteBike(int id);
}