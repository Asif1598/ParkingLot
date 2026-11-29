package com.example.LLD_SDE_2026.ParkingLot.ParkingStrategy;

import com.example.LLD_SDE_2026.ParkingLot.Entity.Payment;
import com.example.LLD_SDE_2026.ParkingLot.enums.PaymentType;

public interface IPaymentStrategy  {
   public boolean doesSupport(PaymentType paymentType);
   public Payment payNow(PaymentType paymentType , Double amount);
              //can have some other payload fields for payment related
}
