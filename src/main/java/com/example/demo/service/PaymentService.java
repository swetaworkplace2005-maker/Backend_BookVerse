package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Payment;

public interface PaymentService {

    // Make Payment
    Payment makePayment(Long orderId, Payment payment);

    // Get Payment By Id
    Payment getPaymentById(Long paymentId);

    // Get All Payments
    List<Payment> getAllPayments();

    // Update Payment Status
    Payment updatePaymentStatus(Long paymentId, String status);

    // Delete Payment
    void deletePayment(Long paymentId);

	long getPayementCount();

}