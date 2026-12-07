
package com.basha.bikeservice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.basha.bikeservice.model.BikeService;
import com.basha.bikeservice.service.BikeServiceService;

@RestController
@RequestMapping("/bikes")
public class BikeServiceController {

    @Autowired
    private BikeServiceService bikeServiceService;

    // Add new bike
    @PostMapping
    public BikeService saveBike(@RequestBody BikeService bikeService) {
        return bikeServiceService.saveBike(bikeService);
    }

    // Get all bikes
    @GetMapping
    public List<BikeService> getAllBikes() {
        return bikeServiceService.getAllBikes();
    }

    // Get bike by ID
    @GetMapping("/{id}")
    public ResponseEntity<BikeService> getBikeById(@PathVariable int id) {
        Optional<BikeService> bike = bikeServiceService.getBikeById(id);

        return bike.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    // Update bike
    @PutMapping("/{id}")
    public BikeService updateBike(
            @PathVariable int id,
            @RequestBody BikeService bikeService) {
        return bikeServiceService.updateBike(id, bikeService);
    }

    // Delete bike
    @DeleteMapping("/{id}")
    public String deleteBike(@PathVariable int id) {
        bikeServiceService.deleteBike(id);
        return "Bike deleted successfully";
    }
}
