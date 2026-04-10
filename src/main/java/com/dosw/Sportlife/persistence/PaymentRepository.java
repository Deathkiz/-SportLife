package com.dosw.Sportlife.persistence;

import com.dosw.Sportlife.core.models.Product;
import com.dosw.Sportlife.core.models.ProductStatus;

import java.util.List;

public interface PaymentRepository {
    List<Product> findByStatusAndCategoryIgnoreCase(ProductStatus status, String category);
    List<Product> findByStatusAndNameContainingIgnoreCase(ProductStatus status, String name);
    List<Product> findByStatus(ProductStatus status);

}
