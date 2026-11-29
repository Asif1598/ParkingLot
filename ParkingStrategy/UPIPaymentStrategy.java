package com.example.LLD_SDE_2026.ParkingLot.ParkingStrategy;

import com.example.LLD_SDE_2026.ParkingLot.Entity.Payment;
import com.example.LLD_SDE_2026.ParkingLot.enums.PaymentType;

public class UPIPaymentStrategy implements IPaymentStrategy{
    @Override
    public boolean doesSupport(PaymentType paymentType) {
        return PaymentType.UPI.equals(paymentType);
    }

    @Override
    public Payment payNow(PaymentType paymentType, Double amount) {
        // Todo make payment maintain statuses success/failure //
        return new Payment();
    }
}
