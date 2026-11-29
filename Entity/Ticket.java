package com.example.LLD_SDE_2026.ParkingLot.Entity;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import javax.swing.*;

@Getter
@Setter @Builder
public class Ticket {
    String TokenNumber;
    String parkedVehicleId;
    String spotId;
    String entryGateNo;
    Double price ;
    String created_at ;
}
