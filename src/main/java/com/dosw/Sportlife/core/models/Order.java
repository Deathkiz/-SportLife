package com.dosw.Sportlife.core.models;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private UUID id;
    private User user;
    private List<Product> items;
    private float total;
    private String transactionId;
    private OrderStatus status;
    private String paymentMethod;
    private LocalDateTime createdAt;

}
