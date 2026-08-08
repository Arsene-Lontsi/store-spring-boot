package com.example.store_spring_boot;

public class OrderService {


    public void placeHolder(){
        var paymentService = new StripePaymentService();
        paymentService.processPayment(500);
    }
}
