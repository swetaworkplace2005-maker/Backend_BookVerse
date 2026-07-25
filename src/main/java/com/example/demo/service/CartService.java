package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Cart;
import com.example.demo.model.CartItem;

public interface CartService {

    Cart getCartByUser(Long userId);

    CartItem addToCart(Long userId, Long book_id, int quantity);

    CartItem updateCartItem(Long cartItemId, int quantity);

    void removeCartItem(Long cartItemId);

    void clearCart(Long userId);

    List<CartItem> getCartItems(Long userId);

}