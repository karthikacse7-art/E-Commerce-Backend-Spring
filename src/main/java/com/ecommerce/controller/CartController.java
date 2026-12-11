
package com.ecommerce.controller;

import com.ecommerce.model.Cart;
import com.ecommerce.model.CartItem;
import com.ecommerce.service.CartService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // 1. Create a new cart
    @PostMapping
    public ResponseEntity<Cart> createCart() {
        return new ResponseEntity<>(
                cartService.createCart(),
                HttpStatus.CREATED
        );
    }

    // 2. Get all carts
    @GetMapping
    public ResponseEntity<List<Cart>> getAllCarts() {
        return ResponseEntity.ok(
                cartService.getAllCarts()
        );
    }

    // 3. Get cart by ID
    @GetMapping("/{cartId}")
    public ResponseEntity<Cart> getCartById(
            @PathVariable Long cartId) {

        return ResponseEntity.ok(
                cartService.getCartById(cartId)
        );
    }

    // 4. Add product to cart
    @PostMapping("/{cartId}/items")
    public ResponseEntity<CartItem> addProductToCart(
            @PathVariable Long cartId,
            @RequestBody Map<String, Object> request) {

        Long productId = Long.valueOf(
                request.get("productId").toString()
        );

        Integer quantity = Integer.valueOf(
                request.get("quantity").toString()
        );

        CartItem item = cartService.addProductToCart(
                cartId, productId, quantity
        );

        return new ResponseEntity<>(
                item,
                HttpStatus.CREATED
        );
    }

    // 5. Get cart items
    @GetMapping("/{cartId}/items")
    public ResponseEntity<List<CartItem>> getCartItems(
            @PathVariable Long cartId) {

        return ResponseEntity.ok(
                cartService.getCartItems(cartId)
        );
    }

    // 6. Update cart item quantity
    @PutMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<CartItem> updateCartItemQuantity(
            @PathVariable Long cartId,
            @PathVariable Long itemId,
            @RequestBody Map<String, Object> request) {

        Integer quantity = Integer.valueOf(
                request.get("quantity").toString()
        );

        return ResponseEntity.ok(
                cartService.updateCartItemQuantity(
                        itemId, quantity
                )
        );
    }

    // 7. Remove product from cart
    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<Void> removeCartItem(
            @PathVariable Long cartId,
            @PathVariable Long itemId) {

        cartService.removeCartItem(cartId, itemId);

        return ResponseEntity.noContent().build();
    }
}
