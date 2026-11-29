package com.example.LLD_SDE_2026.ParkingLot.ParkingStrategy;

import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import com.example.LLD_SDE_2026.ParkingLot.enums.ParkingPriority;
import com.example.VParking.ParkingSlot;

public interface IParkingStrategy {
     boolean doesSupport(ParkingPriority pp) ;
     ParkingSpot getNearestParkingSlot(ParkingPriority pp);

}
