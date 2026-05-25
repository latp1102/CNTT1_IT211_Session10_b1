package org.example.session10_b1.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.session10_b1.model.dto.CartItemRequest;
import org.example.session10_b1.model.entity.CartItem;
import org.example.session10_b1.service.CartService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class CartServiceImpl implements CartService {
    private final List<CartItem> cartItems = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public CartItem addToCart(CartItemRequest request) {
        log.info("Bắt đầu thêm sản phẩm vào giỏ. userId={}, productId={}, quantity={}", request.getUserId(), request.getProductId(), request.getQuantity());
        CartItem existingItem = cartItems.stream().filter(item -> item.getUserId().equals(request.getUserId()) && item.getProductId().equals(request.getProductId())).findFirst().orElse(null);
        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
            log.info("Cộng dồn số lượng thành công. productId={}, totalQuantity={}", existingItem.getProductId(), existingItem.getQuantity());
            return existingItem;
        }
        CartItem newItem = new CartItem(idGenerator.getAndIncrement(), request.getUserId(), request.getProductId(), request.getQuantity());
        cartItems.add(newItem);
        log.info("Thêm mới sản phẩm vào giỏ thành công id={}", newItem.getId());
        return newItem;
    }
    @Override
    public List<CartItem> getCartByUser(String userId) {
        log.info("Lấy giỏ hàng của user={}", userId);
        return cartItems.stream().filter(item -> item.getUserId().equals(userId)).toList();
    }
    @Override
    public List<CartItem> findAll() {
        return cartItems;
    }
    @Override
    public CartItem findById(Long id) {
        return cartItems.stream().filter(item -> item.getId().equals(id)).findFirst().orElseThrow(() -> new RuntimeException("Không tìm thấy CartItem"));
    }
    @Override
    public CartItem update(Long id, CartItemRequest request) {
        CartItem item = findById(id);
        item.setUserId(request.getUserId());
        item.setProductId(request.getProductId());
        item.setQuantity(request.getQuantity());
        log.info("Cập nhật CartItem thành công id={}", id);
        return item;
    }
    @Override
    public void delete(Long id) {
        cartItems.removeIf(item -> item.getId().equals(id));
        log.info("Xóa CartItem thành công id={}", id);
    }
}