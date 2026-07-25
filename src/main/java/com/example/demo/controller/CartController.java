package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Cart;
import com.example.demo.model.CartItem;
import com.example.demo.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // Get Cart By User
    @GetMapping("/user/{userId}")
    public Cart getCartByUser(@PathVariable Long userId) {
        return cartService.getCartByUser(userId);
    }

    // Add Book To Cart
    @PostMapping("/add")
    public CartItem addToCart(
            @RequestParam Long userId,
            @RequestParam Long bookId,
            @RequestParam(defaultValue = "1") int quantity) {

        return cartService.addToCart(userId, bookId, quantity);
    }

    // Update Cart Item Quantity
    @PutMapping("/update/{cartItemId}")
    public CartItem updateCartItem(@PathVariable Long cartItemId,
                                   @RequestParam int quantity) {

        return cartService.updateCartItem(cartItemId, quantity);
    }

    // Remove Item From Cart
    @DeleteMapping("/remove/{cartItemId}")
    public String removeCartItem(@PathVariable Long cartItemId) {

        cartService.removeCartItem(cartItemId);
        return "Cart Item Removed Successfully";
    }

    // Clear User Cart
    @DeleteMapping("/clear/{userId}")
    public String clearCart(@PathVariable Long userId) {

        cartService.clearCart(userId);
        return "Cart Cleared Successfully";
    }

    // Get All Items In Cart
    @GetMapping("/items/{userId}")
    public List<CartItem> getCartItems(@PathVariable Long userId) 
    {

        return cartService.getCartItems(userId);
    }
}