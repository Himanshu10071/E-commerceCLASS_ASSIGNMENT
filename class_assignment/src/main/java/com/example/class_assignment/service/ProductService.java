package com.example.class_assignment.service;

import com.example.class_assignment.model.Product;
import com.example.class_assignment.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product registerProduct(Product newProduct) {
        return repo.save(newProduct);
    }

    public List<Product> findAllProducts() {
        return repo.findAll();
    }
}
