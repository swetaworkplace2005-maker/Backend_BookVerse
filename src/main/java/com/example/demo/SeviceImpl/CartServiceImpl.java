package com.example.demo.SeviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Book;
import com.example.demo.model.Cart;
import com.example.demo.model.CartItem;
import com.example.demo.model.Users;
import com.example.demo.repo.BookRepository;
import com.example.demo.repo.CartItemRepository;
import com.example.demo.repo.CartRepository;
import com.example.demo.repo.UsersRepository;
import com.example.demo.service.CartService;

@Service
public class CartServiceImpl implements CartService {

	@Autowired
	private CartRepository cartRepository;
	
	
	@Autowired 
	private CartItemRepository cartItemRepository;
	
	@Autowired
	private UsersRepository userRepository;
	
	  @Autowired
	    private BookRepository bookRepository;
	
//Get cart by user	
	@Override
	public Cart getCartByUser(Long userId) {
		// TODO Auto-generated method
		
		Users user=userRepository.findById(userId)
				.orElseThrow(()-> new RuntimeException("user not found"));
				
	   Optional<Cart> cart=cartRepository.findByUser(user);
	   
	   return cart.orElseThrow(()-> new RuntimeException("cart not found"));
	   
	
	}
  
	@Override

	public CartItem addToCart(Long userId, Long bookId, int quantity) {

	    Users user = userRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User Not Found"));

	    Book book = bookRepository.findById(bookId)
	            .orElseThrow(() -> new RuntimeException("Book Not Found"));

	    Cart cart = cartRepository.findByUser(user).orElse(null);

	    if (cart == null) {
	        cart = new Cart();
	        cart.setUser(user);
	        cart = cartRepository.save(cart);
	    }

	    CartItem cartItem = new CartItem();
	    cartItem.setCart(cart);
	    cartItem.setBook(book);
	    cartItem.setQuantity(quantity);

	    return cartItemRepository.save(cartItem);
	}

	@Override
	public CartItem updateCartItem(Long cartItemId, int quantity) {
		// TODO Auto-generated method stub
		
		 CartItem cartItem = cartItemRepository.findById(cartItemId)
	                .orElseThrow(() -> new RuntimeException("Cart Item Not Found"));

	        cartItem.setQuantity(quantity);

	        return cartItemRepository.save(cartItem);

	}

	@Override
	public void removeCartItem(Long cartItemId) {
		// TODO Auto-generated method stub
		  CartItem cartItem = cartItemRepository.findById(cartItemId)
	                .orElseThrow(() -> new RuntimeException("Cart Item Not Found"));

	        cartItemRepository.delete(cartItem);
		
	}

	@Override
	public void clearCart(Long userId) {
		// TODO Auto-generated method stub
		   Cart cart = getCartByUser(userId);

	        List<CartItem> items = cartItemRepository.findByCart(cart);

	        cartItemRepository.deleteAll(items);
		
	}

	@Override
	public List<CartItem> getCartItems(Long userId) {
		// TODO Auto-generated method stub
		 Cart cart = getCartByUser(userId);

	        return cartItemRepository.findByCart(cart);
	}
	

}
