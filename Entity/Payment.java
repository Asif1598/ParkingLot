package com.example.LLD_SDE_2026.ParkingLot.Entity;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Payment {
    private Double amount;
    private String invoiceNo;
    String timeStamp;

    //other related Data
    String parkingId;
}
