package com.dosw.Sportlife.core.services;
import com.dosw.Sportlife.core.models.Product;
import com.dosw.Sportlife.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAll(String category, String name) {
        if (category != null && !category.isBlank())
            return productRepository.findByStatusAndCategoryIgnoreCase(Product.ProductStatus.ACTIVE, category);
        if (name != null && !name.isBlank())
            return productRepository.findByStatusAndNameContainingIgnoreCase(Product.ProductStatus.ACTIVE, name);
        return productRepository.findByStatus(Product.ProductStatus.ACTIVE);
    }

    public Product getById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }
}
