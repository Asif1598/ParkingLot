package com.example.LLD_SDE_2026.ParkingLot.service;

import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import com.example.LLD_SDE_2026.ParkingLot.Entity.Ticket;
import com.example.LLD_SDE_2026.ParkingLot.Entity.Vehicle;
import com.example.LLD_SDE_2026.ParkingLot.ParkingStrategy.IParkingStrategy;
import com.example.LLD_SDE_2026.ParkingLot.enums.ParkingPriority;

import java.util.List;

public class EntryGateService {

    List<IParkingStrategy> parkingStrategies; //or Map of all Strategy
    TicketService ticketService;
    ParkingSpotService parkingSpotService;


    public Ticket parkVehicleWithStrategy(String gateNumber, ParkingPriority parkingPriority, Vehicle v) {
        IParkingStrategy strategy = parkingStrategies.stream()
                .filter(iParkingStrategy -> iParkingStrategy.doesSupport(parkingPriority))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("No parking strategy found"));

        ParkingSpot parkingSpot=strategy.getNearestParkingSlot(parkingPriority);
        parkingSpot.setFree(false);
        parkingSpotService.parkVehicle(parkingSpot );

        //get prcie strategy
        Ticket ticket= ticketService.createTicket(parkingSpot,v, gateNumber);
        return ticket;

    }

    // Parkingstrategy parkingStrategy;
    //find parking slot //handling multithreading
    //
    //parkVehicle  , book slot,
    //create token
    //unpart the vehicle
}
