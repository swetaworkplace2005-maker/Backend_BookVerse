package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Payment;
import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Make Payment
    @PostMapping("/pay/{orderId}")
    public Payment makePayment(@PathVariable Long orderId,
                               @RequestBody Payment payment) {

        return paymentService.makePayment(orderId, payment);
    }

    // Get Payment By ID
    @GetMapping("/{paymentId}")
    public Payment getPaymentById(@PathVariable Long paymentId) {

        return paymentService.getPaymentById(paymentId);
    }

    // Get All Payments
    @GetMapping("/all")
    public List<Payment> getAllPayments() {

        return paymentService.getAllPayments();
    }

    // Update Payment Status
    @PutMapping("/status/{paymentId}")
    public Payment updatePaymentStatus(@PathVariable Long paymentId,
                                       @RequestParam String status) {

        return paymentService.updatePaymentStatus(paymentId, status);
    }

    // Delete Payment
    @DeleteMapping("/delete/{paymentId}")
    public String deletePayment(@PathVariable Long paymentId) {

        paymentService.deletePayment(paymentId);
        return "Payment Deleted Successfully";
    }
    
    @GetMapping("/count")
    public long getPayementCount() {
        return paymentService.getPayementCount();
    }
}