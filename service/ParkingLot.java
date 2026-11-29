package com.example.LLD_SDE_2026.ParkingLot.service;

import com.example.LLD_SDE_2026.ParkingLot.Entity.*;
import com.example.LLD_SDE_2026.ParkingLot.enums.ParkingPriority;
import com.example.LLD_SDE_2026.ParkingLot.enums.PaymentType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private final Map<String, EntryGate> entryGates = new HashMap<>();//
    private final Map<String, ExitGate> exitGates = new HashMap<>(); //
    private final List<ParkingFloor> parkingFloors = new ArrayList<>();//

    ExitGateService exitGateService;
    EntryGateService entryGateService;

    public Ticket park(String entryGateNumber, Vehicle vehicle, ParkingPriority priority) {
        EntryGate gate = entryGates.get(entryGateNumber);
        if (gate == null) throw new IllegalArgumentException("Invalid entry gate");
        return entryGateService.parkVehicleWithStrategy(gate.getGateNumber() ,priority, vehicle);
    }

    public Payment unPark(String exitGateNumber, Ticket ticket, Vehicle vehicle, PaymentType paymentType) {
        ExitGate gate = exitGates.get(exitGateNumber);
        if (gate == null) throw new IllegalArgumentException("Invalid exit gate");
        return exitGateService.unParkVehicle(ticket, vehicle, paymentType);
    }

    public List<ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }
}
