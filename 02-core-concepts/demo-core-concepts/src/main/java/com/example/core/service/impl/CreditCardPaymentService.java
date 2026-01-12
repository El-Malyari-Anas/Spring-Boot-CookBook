package com.example.core.service.impl;

import com.example.core.service.PaymentService;
import org.springframework.stereotype.Service;

@Service
public class CreditCardPaymentService implements PaymentService {
    @Override
    public void processPayment() {
        System.out.println("Processing payment via Credit Card...");
    }
}
