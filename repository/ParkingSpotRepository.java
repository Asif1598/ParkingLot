package com.example.LLD_SDE_2026.ParkingLot.repository;

import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingSpotRepository extends JpaRepository {
    ParkingSpot save(ParkingSpot ps);

    ParkingSpot getSpot(String spotId);


}
