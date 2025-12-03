package com.ms.payment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @GetMapping("/{id}")
    public ResponseEntity<?> getPayment(@PathVariable String id) {
        Map<String, Object> payment = new HashMap<>();
        payment.put("id", id);
        payment.put("orderId", "1");
        payment.put("amount", 2700);
        payment.put("method", "Credit Card");
        payment.put("status", "Paid");
        payment.put("transactionId", "TXN123456789");
        return ResponseEntity.ok().body(payment);
    }
}
