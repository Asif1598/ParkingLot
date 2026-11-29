package com.example.LLD_SDE_2026.ParkingLot.service;

import com.example.LLD_SDE_2026.ParkingLot.Entity.Payment;
import com.example.LLD_SDE_2026.ParkingLot.Entity.Ticket;
import com.example.LLD_SDE_2026.ParkingLot.Entity.Vehicle;
import com.example.LLD_SDE_2026.ParkingLot.enums.PaymentType;

public class ExitGateService {

    PaymentService paymentService;

    ParkingSpotService parkingSpotService;

    public Payment unParkVehicle(Ticket ticket , Vehicle vehicle, PaymentType paymentType){
        if(validateVehicle(ticket,vehicle)){
            Payment payment  =paymentService.makePayment(paymentType, ticket.getPrice());
            parkingSpotService.unParkVehicle(ticket);
            return payment;
        } else{
            new Throwable("No matching vehicle or ticket found");
        }
        return null;
    }
    //validate the token & vehicle
    boolean validateVehicle(Ticket ticket , Vehicle vehicle){
        return true; //todo
    }
}
