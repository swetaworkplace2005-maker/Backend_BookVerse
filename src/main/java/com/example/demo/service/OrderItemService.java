package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;

public interface OrderItemService {

    OrderItem addOrderItem(OrderItem orderItem);

    OrderItem getOrderItemById(Long orderItemId);

    List<OrderItem> getAllOrderItems();

    List<OrderItem> getOrderItemsByOrder(Long orderId);

    OrderItem updateOrderItem(Long orderItemId, OrderItem orderItem);

    void deleteOrderItem(Long orderItemId);
    
    


	
}