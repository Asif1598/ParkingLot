package com.example.LLD_SDE_2026.ParkingLot.Entity;

import com.example.FirstSpring.ParkingDesign.Token;
import com.example.LLD_SDE_2026.OnlineService_Amazon.Service.PaymentService;
import com.example.LLD_SDE_2026.ParkingLot.ParkingStrategy.IParkingStrategy;
import com.example.LLD_SDE_2026.ParkingLot.enums.ParkingPriority;
import com.example.LLD_SDE_2026.ParkingLot.enums.VehicleType;
import com.example.LLD_SDE_2026.ParkingLot.repository.ParkingSpotRepository;
import com.example.LLD_SDE_2026.ParkingLot.repository.TicketRepository;
import com.example.LLD_SDE_2026.ParkingLot.service.ParkingSpotService;
import com.example.LLD_SDE_2026.ParkingLot.service.TicketService;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class EntryGate {
    private String gateNumber;
    private String gateName;
    List<IParkingStrategy>parkingStrategies; //or Map of all Strategy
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
