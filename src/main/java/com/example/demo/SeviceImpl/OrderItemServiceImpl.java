package com.example.demo.SeviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.repo.OrderItemRepository;
import com.example.demo.repo.OrderRepository;
import com.example.demo.service.OrderItemService;


@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public OrderItem addOrderItem(OrderItem orderItem) {

        return orderItemRepository.save(orderItem);
    }

    @Override
    public OrderItem getOrderItemById(Long orderItemId) {

        return orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new RuntimeException("Order Item Not Found"));
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        return orderItemRepository.findAll();
    }

    @Override
    public List<OrderItem> getOrderItemsByOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));

        return orderItemRepository.findByOrder(order);
    }

    @Override
    public OrderItem updateOrderItem(Long orderItemId, OrderItem orderItem) {

        OrderItem existingItem = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new RuntimeException("Order Item Not Found"));

        existingItem.setBook(orderItem.getBook());
        existingItem.setQuantity(orderItem.getQuantity());
        existingItem.setPrice(orderItem.getPrice());

        return orderItemRepository.save(existingItem);
    }

    @Override
    public void deleteOrderItem(Long orderItemId) {

        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new RuntimeException("Order Item Not Found"));

        orderItemRepository.delete(item);
    }



}