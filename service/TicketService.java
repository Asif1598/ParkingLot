package com.example.LLD_SDE_2026.ParkingLot.service;

import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import com.example.LLD_SDE_2026.ParkingLot.Entity.Ticket;
import com.example.LLD_SDE_2026.ParkingLot.Entity.Vehicle;
import com.example.LLD_SDE_2026.ParkingLot.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Value;

public class TicketService {
    TicketRepository ticketRepository;

    public Ticket createTicket(ParkingSpot parkingSpot, Vehicle v,String gateNumber ){
        Double amount=10.0;
        Ticket ticket=Ticket.builder().spotId(parkingSpot.getSlotId()).parkedVehicleId(v.toString())
                .price(amount).created_at("12:30")
                .entryGateNo(gateNumber)
                .build();
      return   ticketRepository.save(ticket);
    }

    //todo get ticket etc
}
