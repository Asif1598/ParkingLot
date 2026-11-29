package com.example.LLD_SDE_2026.ParkingLot.Entity;

import com.example.LLD_SDE_2026.ParkingLot.enums.PaymentType;
import com.example.LLD_SDE_2026.ParkingLot.service.ParkingSpotService;
import com.example.LLD_SDE_2026.ParkingLot.service.PaymentService;

public class ExitGate {
    private String gateNumber;

    PaymentService paymentService;

    ParkingSpotService parkingSpotService;

  public Payment unParkVehicle(Ticket ticket , Vehicle vehicle, PaymentType paymentType){
        if(validateVehicle(ticket,vehicle)){
        Payment payment  =paymentService.makePayment(paymentType,ticket.price);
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
