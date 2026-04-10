package com.dosw.Sportlife.controller.dtos.response;

import com.dosw.Sportlife.core.models.OrderStatus;
import com.dosw.Sportlife.core.models.Product;
import com.dosw.Sportlife.core.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDTO {
    private UUID id;
    private User user;
    private List<Product> items;
    private float total;
    private String transactionId;
    private OrderStatus status;
    private String paymentMethod;
    private LocalDateTime createdAt;

}
