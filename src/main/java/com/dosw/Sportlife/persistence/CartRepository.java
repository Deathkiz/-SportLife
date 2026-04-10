package com.dosw.Sportlife.persistence;

import com.dosw.Sportlife.core.models.Cart;

import java.util.Optional;
import java.util.UUID;

public interface CartRepository {
    Optional<Cart> findByUserId(UUID userId);
}
