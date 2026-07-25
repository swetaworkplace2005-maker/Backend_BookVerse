package com.example.demo.SeviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Order;
import com.example.demo.model.Payment;
import com.example.demo.repo.OrderRepository;
import com.example.demo.repo.PaymentRepository;
import com.example.demo.service.PaymentService;
import com.razorpay.RazorpayClient;


@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;
    
  
  
    // Make Payment
    @Override
    public Payment makePayment(Long orderId, Payment payment) {

        System.out.println("==================================");
        System.out.println("Status = " + payment.getPaymentStatus());
        System.out.println("Method = " + payment.getPaymentMethod());
        System.out.println("==================================");

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));

        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());

        return paymentRepository.save(payment);
    }

    // Get Payment By Id
    @Override
    public Payment getPaymentById(Long paymentId) {

        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment Not Found"));
    }

    // Get All Payments
    @Override
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    // Update Payment Status
    @Override
    public Payment updatePaymentStatus(Long paymentId, String status) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment Not Found"));

        payment.setPaymentStatus(status);

        return paymentRepository.save(payment);
    }

    // Delete Payment
    @Override
    public void deletePayment(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment Not Found"));

        paymentRepository.delete(payment);
    }

	@Override
	public long getPayementCount() {
		// TODO Auto-generated method stub
		return paymentRepository.count();
	}

}