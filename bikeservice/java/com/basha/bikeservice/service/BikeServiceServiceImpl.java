package com.basha.bikeservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.basha.bikeservice.model.BikeService;
import com.basha.bikeservice.repo.BikeServiceRepo;

@Service
public class BikeServiceServiceImpl implements BikeServiceService {

    @Autowired
    private BikeServiceRepo bikeServiceRepo;

    @Override
    public BikeService saveBike(BikeService bikeService) {
        return bikeServiceRepo.save(bikeService);
    }

    @Override
    public List<BikeService> getAllBikes() {
        return bikeServiceRepo.findAll();
    }

    @Override
    public Optional<BikeService> getBikeById(int id) {
        return bikeServiceRepo.findById(id);
    }

    @Override
    public BikeService updateBike(int id, BikeService bikeService) {
        BikeService existingBike = bikeServiceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Bike not found"));

        existingBike.setBikeModel(bikeService.getBikeModel());
        existingBike.setNumberPlate(bikeService.getNumberPlate());
        existingBike.setMobileNumber(bikeService.getMobileNumber());

        return bikeServiceRepo.save(existingBike);
    }

    @Override
    public void deleteBike(int id) {
        bikeServiceRepo.deleteById(id);
    }
}