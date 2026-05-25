package org.example.session10_b1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_b1.model.dto.CartItemRequest;
import org.example.session10_b1.model.entity.CartItem;
import org.example.session10_b1.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
@Slf4j

public class CartController {
    private final CartService cartService;
    @PostMapping
    public CartItem addToCart(@Valid  @RequestBody CartItemRequest request) {
        log.info("Nhận request vào giỏ");
        return cartService.addToCart(request);
    }
    @GetMapping("/{userId}")
    public List<CartItem> getCartByUser(@PathVariable("userId") String userId) {
        log.info("Lấy giỏ hàng của userId={}", userId);
        return cartService.getCartByUser(userId);
    }
}
