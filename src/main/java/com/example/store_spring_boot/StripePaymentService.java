package com.example.store_spring_boot;

public class StripePaymentService {
    public void processPayment(double amount){
        System.out.println("STRIPE");
        System.out.println("Amount: $" + amount);
    }
}
