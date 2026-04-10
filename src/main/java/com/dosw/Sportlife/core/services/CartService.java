package com.dosw.Sportlife.core.services;
import com.dosw.Sportlife.controller.dtos.request.AddToCartRequest;
import com.dosw.Sportlife.core.models.*;
import com.dosw.Sportlife.persistence.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public Cart addItem(UUID userId, AddToCartRequest req) {
        Product product = productRepository.findById(req.getProductId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (!product.isActive())
            throw new RuntimeException("El producto no está disponible");

        if (!product.hasStock(req.getQuantity()))
            throw new RuntimeException("Stock insuficiente. Disponible: " + product.getStock());

        Cart cart = cartRepository.findByUserId(userId)
                .orElse(Cart.builder().userId(userId).build());

        // Si el producto ya está en el carrito, actualizar cantidad
        cart.getItems().removeIf(i -> i.getProductId().equals(req.getProductId()));
        cart.getItems().add(CartItem.builder()
                .productId(product.getId())
                .productName(product.getName())
                .quantity(req.getQuantity())
                .unitPrice(product.getPrice())
                .build());

        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    public Cart getCart(UUID userId) {
        return cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado"));
    }

    public void clearCart(UUID userId) {
        cartRepository.findByUserId(userId).ifPresent(cartRepository::delete);
    }