package com.example.class_assignment.repository;

import com.example.class_assignment.model.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CartRepository extends MongoRepository<CartItem, String> {
    List<CartItem> findAllByUserId(String userId);
    void removeByUserId(String userId);
}
