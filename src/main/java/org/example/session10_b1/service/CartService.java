package org.example.session10_b1.service;

import org.example.session10_b1.model.dto.CartItemRequest;
import org.example.session10_b1.model.entity.CartItem;

import java.util.List;

public interface CartService {
    CartItem addToCart(CartItemRequest request);
    List<CartItem> getCartByUser(String userId);
    List<CartItem> findAll();
    CartItem findById(Long id);
    CartItem update(Long id, CartItemRequest cartItemRequest);
    void delete(Long id);

}
