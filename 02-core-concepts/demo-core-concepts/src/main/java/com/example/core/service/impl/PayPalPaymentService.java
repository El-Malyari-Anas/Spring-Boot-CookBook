package com.example.core.service.impl;

import com.example.core.service.PaymentService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary // This will be chosen by default if no Qualifier is provided
public class PayPalPaymentService implements PaymentService {
    @Override
    public void processPayment() {
        System.out.println("Processing payment via PayPal...");
    }
}
