package com.example.LLD_SDE_2026.ParkingLot.repository;

import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import com.example.VParking.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParkingFloorRepository extends JpaRepository {
       List<ParkingSpot>findByFloorIdAndAvailable(int floorId);
       ParkingSpot findFirstByFloorIdAndAvailable(int floorId);

       ParkingSpot getParkingSportById(int id);
       ParkingSpot save(ParkingSpot parkingSlot);
       ParkingSpot getAvailableParkingSpot(int floorId);
}
