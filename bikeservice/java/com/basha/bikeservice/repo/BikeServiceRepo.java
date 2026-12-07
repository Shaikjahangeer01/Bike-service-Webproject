package com.basha.bikeservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.basha.bikeservice.model.BikeService;

@Repository
public interface BikeServiceRepo extends JpaRepository<BikeService, Integer> {

}