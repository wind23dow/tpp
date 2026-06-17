package com.taskflow.tpp.controller;

import com.taskflow.tpp.model.Product;
import com.taskflow.tpp.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductRepository productRepository;

    @GetMapping
    public List<Product> getAll() { return productRepository.findAll(); }

    @PostMapping
    public Product create(@RequestBody Product product) { return productRepository.save(product); }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }
}