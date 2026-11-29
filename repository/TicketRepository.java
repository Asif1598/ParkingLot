package com.example.LLD_SDE_2026.ParkingLot.repository;


import com.example.LLD_SDE_2026.ParkingLot.Entity.Ticket;

public interface TicketRepository {
    Ticket save(Ticket t);
    Ticket getToken(String tokenId);
}
