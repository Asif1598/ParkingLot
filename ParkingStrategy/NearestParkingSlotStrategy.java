package com.example.LLD_SDE_2026.ParkingLot.ParkingStrategy;

import com.example.FirstSpring.ElevatorSystemDesign.Floor;
import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingFloor;
import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import com.example.LLD_SDE_2026.ParkingLot.enums.ParkingPriority;
import com.example.LLD_SDE_2026.ParkingLot.service.ParkingFloorService;
import com.example.VParking.ParkingSlot;

import java.util.List;

public class NearestParkingSlotStrategy implements IParkingStrategy{
    List<ParkingFloor>floors;

    ParkingFloorService parkingFloorService;
    @Override
    public boolean doesSupport(ParkingPriority pp) {
        return ParkingPriority.NEAREST.equals(pp);
    }

    @Override
    public ParkingSpot getNearestParkingSlot(ParkingPriority pp ) {
         for (ParkingFloor floor:floors){ //starting from 0 floor
             ParkingSpot parkingSpot=parkingFloorService.getFirstParkingSpot(floor.getFloorNo());
             return parkingSpot;
         }
         return null ;// incase of all slots are filled vehicle has to wait
    }
}
