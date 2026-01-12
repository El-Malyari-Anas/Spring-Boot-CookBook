package com.example.core.service;

import com.example.core.component.BeanLifecycleDemo;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final PaymentService paymentService;
    private final PaymentService creditCardService;

    // We can inject multiple implementations
    public OrderService(PaymentService paymentService,
            @Qualifier("creditCardPaymentService") PaymentService creditCardService,
            BeanLifecycleDemo demo) { // Just injecting to trigger its creation
        this.paymentService = paymentService; // Will be PayPal (Primary)
        this.creditCardService = creditCardService; // Will be CreditCard (Qualifier)
    }

    public void checkout() {
        System.out.println("--- Checkout Started ---");
        System.out.print("Default Payment: ");
        paymentService.processPayment();

        System.out.print("Specific Payment: ");
        creditCardService.processPayment();
        System.out.println("--- Checkout Finished ---");
    }
}
