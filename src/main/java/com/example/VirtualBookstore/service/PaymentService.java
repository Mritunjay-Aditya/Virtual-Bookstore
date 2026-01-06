package com.example.VirtualBookstore.service;



//PaymentService.java (stub)
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
public String createPaymentIntent(String currency, long amountMinorUnits, String description) {
 // integrate Stripe SDK: create PaymentIntent, return its id
 // integrate PayPal: create Order, return purchaseUnit id
 // For now, mock:
 return "PAY-" + java.util.UUID.randomUUID();
}
}
