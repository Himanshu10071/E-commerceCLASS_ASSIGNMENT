package com.example.class_assignment.controller;

import com.example.class_assignment.model.Product;
import com.example.class_assignment.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.registerProduct(product);
    }

    @GetMapping
    public List<Product> listProducts() {
        return service.findAllProducts();
    }
}
