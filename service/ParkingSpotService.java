package com.example.LLD_SDE_2026.ParkingLot.service;

import com.example.LLDPractice_2026.RideSharing.Model.Vehicle;
import com.example.LLD_SDE_2026.ParkingLot.Entity.ParkingSpot;
import com.example.LLD_SDE_2026.ParkingLot.Entity.Ticket;
import com.example.LLD_SDE_2026.ParkingLot.repository.ParkingSpotRepository;

public class ParkingSpotService {
    ParkingSpotRepository parkingSpotRepository;



    public ParkingSpot  unParkVehicle(Ticket ticket){
        ParkingSpot ps=  parkingSpotRepository.getSpot(ticket.getSpotId());
        ps.setFree(true);
        return  parkingSpotRepository.save(ps);
    }

    public synchronized ParkingSpot parkVehicle(ParkingSpot parkingSpot) {
        ParkingSpot ps = parkingSpotRepository.getSpot(parkingSpot.getSlotId());
        if (!ps.isFree()) {
            throw new NullPointerException(ps.getSlotId());
        }
        ps.setFree(false);
        return parkingSpotRepository.save(ps);
    }
}
