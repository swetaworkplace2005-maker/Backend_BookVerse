package com.example.demo.SeviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Cart;
import com.example.demo.model.CartItem;
import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.model.Users;
import com.example.demo.repo.CartItemRepository;
import com.example.demo.repo.CartRepository;
import com.example.demo.repo.OrderItemRepository;
import com.example.demo.repo.OrderRepository;
import com.example.demo.repo.UsersRepository;
import com.example.demo.service.OrderService;
import com.example.demo.model.Book;
import com.example.demo.repo.BookRepository;


@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UsersRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    // Place Order
    @Autowired
    private BookRepository bookRepository;
    
    
    @Override
    public Order placeOrder(Long userId) {

        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart Not Found"));

        List<CartItem> cartItems = cartItemRepository.findByCart(cart);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is Empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderStatus("Pending");
        order.setTotalAmount(0);

        order = orderRepository.save(order);

        double totalAmount = 0;

        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems) {

            Book book = cartItem.getBook();

            // Check if enough stock is available
            if (book.getQuantity() < cartItem.getQuantity()) {
                throw new RuntimeException(
                        "Only " + book.getQuantity() +
                        " copies of \"" + book.getTitle() + "\" are available.");
            }

            // Reduce stock
            book.setQuantity(book.getQuantity() - cartItem.getQuantity());

            // Save updated book quantity
            bookRepository.save(book);

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setBook(book);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(book.getPrice());

            totalAmount += book.getPrice() * cartItem.getQuantity();

            orderItemRepository.save(orderItem);

            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);
        order.setTotalAmount(totalAmount);

        orderRepository.save(order);

        // Empty cart after placing order
        cartItemRepository.deleteAll(cartItems);

        return order;
    }

    // Get Order By Id
    @Override
    public Order getOrderById(Long orderId) {

        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));
    }

    // Get Orders By User
    @Override
    public List<Order> getOrdersByUser(Long userId) {

        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        return orderRepository.findByUser(user);
    }

    // Update Order Status
    @Override
    public Order updateOrderStatus(Long orderId, String status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));

        order.setOrderStatus(status);

        return orderRepository.save(order);
    }

    // Cancel Order
    @Override
    public void cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));

        order.setOrderStatus("Cancelled");

        orderRepository.save(order);
    }
    
    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

	@Override
	public long getBookCount() {
		// TODO Auto-generated method stub
		return orderRepository.count();
	}
	
	

}