package com.example.class_assignment.controller;

import com.example.class_assignment.dto.AddToCartRequest;
import com.example.class_assignment.model.CartItem;
import com.example.class_assignment.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public CartItem addItem(@RequestBody AddToCartRequest req) {
        CartItem item = new CartItem();
        item.setUserId(req.userId);
        item.setProductId(req.productId);
        item.setQuantity(req.quantity);
        return service.addItemToCart(item);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable String userId) {
        return service.retrieveCart(userId);
    }

    @DeleteMapping("/{userId}/clear")
    public String clearCart(@PathVariable String userId) {
        service.emptyCart(userId);
        return "Cart cleared successfully";
    }
}
