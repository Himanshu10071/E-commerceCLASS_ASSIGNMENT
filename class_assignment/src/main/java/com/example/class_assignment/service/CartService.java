package com.example.class_assignment.service;

import com.example.class_assignment.model.CartItem;
import com.example.class_assignment.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository repo;

    public CartService(CartRepository repo) {
        this.repo = repo;
    }

    public CartItem addItemToCart(CartItem item) {
        return repo.save(item);
    }

    public List<CartItem> retrieveCart(String userId) {
        return repo.findAllByUserId(userId);
    }

    public void emptyCart(String userId) {
        repo.removeByUserId(userId);
    }
}
