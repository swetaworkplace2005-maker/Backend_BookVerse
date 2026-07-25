package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Order;

public interface OrderService {
	Order placeOrder(Long userId);

    List<Order> getOrdersByUser(Long userId);

    Order getOrderById(Long orderId);

    Order updateOrderStatus(Long orderId, String status);

    void cancelOrder(Long orderId);
    List<Order> getAllOrders();

	long getBookCount();
}
