
package com.ecommerce.service;

import com.ecommerce.model.Cart;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Product;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    // 1. Create a new cart
    public Cart createCart() {
        return cartRepository.save(new Cart());
    }

    // 2. Get all carts
    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    // 3. Get cart by ID
    public Cart getCartById(Long cartId) {
        return cartRepository.findById(cartId)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));
    }

    // 4. Add product to cart
    @Transactional
    public CartItem addProductToCart(Long cartId,
                                     Long productId,
                                     Integer quantity) {

        Cart cart = getCartById(cartId);

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        if (quantity == null || quantity < 1) {
            throw new RuntimeException(
                    "Quantity must be at least 1");
        }

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);

        return cartItemRepository.save(item);
    }

    // 5. Get cart items
    public List<CartItem> getCartItems(Long cartId) {
        getCartById(cartId);
        return cartItemRepository.findByCartId(cartId);
    }

    // 6. Update cart item quantity
    @Transactional
    public CartItem updateCartItemQuantity(Long itemId,
                                           Integer quantity) {

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        if (quantity == null || quantity < 1) {
            throw new RuntimeException(
                    "Quantity must be at least 1");
        }

        if (item.getProduct().getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        item.setQuantity(quantity);

        return cartItemRepository.save(item);
    }

    // 7. Remove product from cart
    @Transactional
    public void removeCartItem(Long cartId, Long itemId) {

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        if (!item.getCart().getId().equals(cartId)) {
            throw new RuntimeException(
                    "Cart item does not belong to this cart");
        }

        cartItemRepository.delete(item);
    }
}
