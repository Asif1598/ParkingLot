package com.example.LLD_SDE_2026.ParkingLot.Entity;

import com.example.LLD_SDE_2026.ParkingLot.repository.ParkingFloorRepository;
import com.example.LLD_SDE_2026.ParkingLot.service.ParkingLot;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter @Builder
public class ParkingFloor {
    ParkingFloorRepository parkingFloorRepository;
    private int floorNo;
    List<ParkingLot>parkingLots;
   public List<ParkingSpot> getAllParkingSpots(int floorNo){
      return  parkingFloorRepository.findByFloorIdAndAvailable(floorNo);
    }

    public ParkingSpot getAvailableParkingSpot(int floorNo){
        return  parkingFloorRepository.getAvailableParkingSpot(floorNo);
    }
}
