package com.example.LLD_SDE_2026.ParkingLot.service;

import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import com.example.LLD_SDE_2026.ParkingLot.repository.ParkingFloorRepository;

import java.util.List;

public class ParkingFloorService {

    ParkingFloorRepository parkingFloorRepository;

    public List<ParkingSpot> getAllParkingSpots(int floorNo){
        return  parkingFloorRepository.findByFloorIdAndAvailable(floorNo);
    }

    public ParkingSpot getFirstParkingSpot(int floorNo){
        return  parkingFloorRepository.findFirstByFloorIdAndAvailable(floorNo);
    }

}
