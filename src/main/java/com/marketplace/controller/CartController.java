package com.marketplace.controller;

import com.marketplace.entity.Cart;
import com.marketplace.entity.CartItem;
import com.marketplace.repository.CartRepository;
import com.marketplace.repository.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @GetMapping
    public ResponseEntity<?> getCart() {
        // TODO: Get current user ID from authentication
        UUID userId = getCurrentUserId();
        if (userId == null) {
            return ResponseEntity.status(401).build();
        }

        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = new Cart(userId);
                    return cartRepository.save(newCart);
                });

        List<CartItem> items = cartItemRepository.findByCartId(cart.getId());

        return ResponseEntity.ok(Map.of(
                "id", cart.getId(),
                "items", items,
                "createdAt", cart.getCreatedAt(),
                "updatedAt", cart.getUpdatedAt()
        ));
    }

    @PostMapping("/items")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> request) {
        UUID userId = getCurrentUserId();
        if (userId == null) {
            return ResponseEntity.status(401).build();
        }

        // TODO: Implement add to cart logic
        return ResponseEntity.ok(Map.of("message", "Add to cart - TODO"));
    }

    @PatchMapping("/items/{itemId}")
    public ResponseEntity<?> updateCartItem(@PathVariable UUID itemId, @RequestBody Map<String, Object> request) {
        // TODO: Implement update cart item
        return ResponseEntity.ok(Map.of("message", "Update cart item - TODO"));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<?> removeFromCart(@PathVariable UUID itemId) {
        // TODO: Implement remove from cart
        cartItemRepository.deleteById(itemId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/apply-coupon")
    public ResponseEntity<?> applyCoupon(@RequestBody Map<String, String> request) {
        // TODO: Implement coupon application
        return ResponseEntity.ok(Map.of("message", "Apply coupon - TODO"));
    }

    private UUID getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getName() != null) {
            // TODO: Extract user ID from authentication properly
            return null; // Placeholder
        }
        return null;
    }
}
