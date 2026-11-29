package com.example.LLD_SDE_2026.ParkingLot.Entity;

import com.example.LLD_SDE_2026.ParkingLot.repository.ParkingFloorRepository;
import com.example.LLD_SDE_2026.ParkingLot.service.ParkingLot;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter @Builder
public class ParkingFloor {
    private int floorNo;
    List<ParkingSpot> parkingLots;
}
