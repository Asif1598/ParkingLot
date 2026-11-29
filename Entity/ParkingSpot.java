package com.example.LLD_SDE_2026.ParkingLot.Entity;

import com.example.LLD_SDE_2026.ParkingLot.enums.ParkingSlotType;
import com.example.VParking.ParkingSlot;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ParkingSpot {
    private String slotId;
    ParkingSlotType parkingSlotType;

   private boolean isFree;
}
