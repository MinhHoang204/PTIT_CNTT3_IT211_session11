package main.bai1.service;

import com.example.cart.dto.AddCartItemRequest;
import com.example.cart.entity.CartItem;
import java.util.List;

public interface CartService {
    CartItem addToCart(AddCartItemRequest request);
    List<CartItem> getCartByUserId(String userId);
    CartItem update(Long id, Integer quantity);
    void delete(Long id);
    List<CartItem> findAll();
}