package com.dosw.Sportlife.controller;
import com.dosw.sportlife.dto.response.ApiResponse;
import com.dosw.sportlife.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "Productos")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Listar productos activos con filtros opcionales")
    public ResponseEntity<ApiResponse<?>> getAll(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(ApiResponse.ok("OK", productService.getAll(category, name)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Ver detalle de un producto")
    public ResponseEntity<ApiResponse<?>> getById(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.ok("OK", productService.getById(id)));
    }
