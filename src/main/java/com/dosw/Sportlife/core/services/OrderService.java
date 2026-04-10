package com.dosw.Sportlife.core.services;
import com.dosw.Sportlife.controller.dtos.request.*;
import com.dosw.Sportlife.core.models.*;
import com.dosw.Sportlife.persistence.;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final ProductRepository productRepository;

    public Order checkout(UUID userId, OrderRequestDTO req) {
        Cart cart = cartService.getCart(userId);

        if (cart.getItems().isEmpty())
            throw new RuntimeException("El carrito está vacío");

        // Construir items de la orden
        List<OrderItem> orderItems = cart.getItems().stream().map(ci -> {
            Product p = productRepository.findById(ci.getProductId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + ci.getProductId()));
            if (!p.hasStock(ci.getQuantity()))
                throw new RuntimeException("Sin stock para: " + p.getName());
            return OrderItem.builder()
                    .productId(ci.getProductId())
                    .productName(ci.getProductName())
                    .quantity(ci.getQuantity())
                    .unitPrice(ci.getUnitPrice())
                    .build();
        }).toList();

        // Simular pasarela de pago (50% probabilidad de éxito para demo)
        boolean paymentApproved = Math.random() > 0.3;

        Order order = Order.builder()
                .userId(userId)
                .total(cart.getTotal())
                .paymentMethod(req.getPaymentMethod())
                .status(paymentApproved ? Order.OrderStatus.PAID : Order.OrderStatus.REJECTED)
                .transactionId(paymentApproved ? "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase() : null)
                .build();

        order = orderRepository.save(order);

        // Vincular orden a los items
        for (OrderItem item : orderItems) item.setOrder(order);
        order.setItems(orderItems);
        order = orderRepository.save(order);

        // Si pago fue aprobado, descontar stock y limpiar carrito
        if (paymentApproved) {
            cart.getItems().forEach(ci -> {
                productRepository.findById(ci.getProductId()).ifPresent(p -> {
                    p.setStock(p.getStock() - ci.getQuantity());
                    productRepository.save(p);
                });
            });
            cartService.clearCart(userId);
        }

        return order;
    }

    public Order retryPayment(UUID orderId, UUID userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        if (!order.getUserId().equals(userId))
            throw new RuntimeException("No autorizado");

        if (!Order.OrderStatus.REJECTED.equals(order.getStatus()))
            throw new RuntimeException("Solo se puede reintentar una orden REJECTED");

        boolean approved = Math.random() > 0.3;
        order.setStatus(approved ? Order.OrderStatus.PAID : Order.OrderStatus.REJECTED);
        if (approved) order.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        return orderRepository.save(order);
    }
}
