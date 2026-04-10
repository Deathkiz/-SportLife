package com.dosw.Sportlife.persistence;

import java.util.List;
import java.util.UUID;

public interface OrderRepository {
    List<OrderRepository> findByUserId(UUID userId);
}
