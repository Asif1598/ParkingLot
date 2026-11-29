package com.example.LLD_SDE_2026.ParkingLot.service;

import com.example.LLD_SDE_2026.ParkingLot.Entity.Payment;
import com.example.LLD_SDE_2026.ParkingLot.ParkingStrategy.IPaymentStrategy;
import com.example.LLD_SDE_2026.ParkingLot.enums.PaymentType;
import com.example.LLD_SDE_2026.ParkingLot.repository.PaymentRepository;

import java.util.List;
import java.util.stream.Collectors;

public class PaymentService {
   List<IPaymentStrategy> iPaymentStrategy;
   PaymentRepository paymentRepository ;
  public Payment makePayment(PaymentType paymentType ,Double amount){
      IPaymentStrategy iPS = iPaymentStrategy.stream().filter(p -> p.doesSupport(paymentType)).findFirst().get();
      Payment payment= iPS.payNow(paymentType ,amount);
      paymentRepository.save(payment);
      return payment;
  }
}
