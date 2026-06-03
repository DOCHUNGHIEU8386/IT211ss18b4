package com.example.it211ss18b2.controller;

import com.example.it211ss18b2.entity.Product;
import com.example.it211ss18b2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // USER - STAFF - ADMIN
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // STAFF - ADMIN
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public Product create(
            @RequestBody Product product) {

        return productService.create(product);
    }

    // STAFF - ADMIN
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public Product update(
            @PathVariable Long id,
            @RequestBody Product product) {

        return productService.update(id, product);
    }

    // STAFF - ADMIN
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public String delete(
            @PathVariable Long id) {

        productService.delete(id);

        return "Delete Successfully";
    }
}